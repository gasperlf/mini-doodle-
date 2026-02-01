package com.doodle.mini.infrastructure.in.resources;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.ProblemDetail;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.doodle.mini.domain.commands.CreateSlotCommand;
import com.doodle.mini.domain.entities.Slot;
import com.doodle.mini.domain.exceptions.InvalidSlotException;
import com.doodle.mini.domain.exceptions.NotFoundResourceException;
import com.doodle.mini.domain.port.in.SlotService;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.domain.vo.SlotStatus;
import com.doodle.mini.infrastructure.in.dto.request.CreateSlotRequest;
import com.doodle.mini.infrastructure.in.dto.response.UserResponse;
import com.doodle.mini.infrastructure.in.mappers.SlotMapper;

@WebMvcTest(SlotResource.class)
@Import({SlotMapper.class})
class SlotResourceTest extends AbstractWebMvcTest {

    @MockitoBean SlotService slotService;

    @Autowired SlotMapper slotMapper;

    @Test
    void shouldCreateSlot() throws Exception {
        // arrange
        CreateSlotRequest createSlotRequest =
                CreateSlotRequest.builder()
                        .startTime(Instant.now())
                        .endTime(Instant.now().plus(1, ChronoUnit.HOURS))
                        .build();

        when(slotService.createSlot(any(CreateSlotCommand.class)))
                .thenReturn(
                        Slot.builder()
                                .id(ID.getId(UUID.randomUUID()))
                                .status(SlotStatus.FREE)
                                .startTime(createSlotRequest.getStartTime())
                                .endTime(createSlotRequest.getEndTime())
                                .duration(60L)
                                .build());

        final String body = mapper.writeValueAsString(createSlotRequest);

        var resultActionsResponse =
                executeRequestWithBody(
                        post("/users/085a7443-279d-461a-b5ce-19499b6e9767/slots"), body);

        var resultAction = resultActionsResponse.andReturn();
        validateStatusAndHeaders(resultActionsResponse, CREATED.value());

        UserResponse result =
                mapper.readValue(
                        resultAction.getResponse().getContentAsString(), UserResponse.class);
        Assertions.assertNotNull(result);
    }

    @Test
    void shouldCreateSlotBadRequest() throws Exception {
        // arrange

        when(slotService.createSlot(any(CreateSlotCommand.class)))
                .thenThrow(new NotFoundResourceException("no calendar found"));

        CreateSlotRequest createSlotRequest =
                CreateSlotRequest.builder()
                        .startTime(Instant.now())
                        .endTime(Instant.now().plus(1, ChronoUnit.HOURS))
                        .build();

        final String body = mapper.writeValueAsString(createSlotRequest);

        var resultActionsResponse =
                executeRequestWithBody(
                        post("/users/085a7443-279d-461a-b5ce-19499b6e9767/slots"), body);

        var resultAction = resultActionsResponse.andReturn();
        validateStatusAndHeaderFailed(resultActionsResponse, BAD_REQUEST.value());

        ProblemDetail result =
                mapper.readValue(
                        resultAction.getResponse().getContentAsString(), ProblemDetail.class);
        Assertions.assertNotNull(result);
    }

    @Test
    void shouldCreateSlotOverlapping() throws Exception {
        // arrange

        when(slotService.createSlot(any(CreateSlotCommand.class)))
                .thenThrow(new InvalidSlotException("Overlapping message"));

        CreateSlotRequest createSlotRequest =
                CreateSlotRequest.builder()
                        .startTime(Instant.now())
                        .endTime(Instant.now().plus(1, ChronoUnit.HOURS))
                        .build();

        final String body = mapper.writeValueAsString(createSlotRequest);

        var resultActionsResponse =
                executeRequestWithBody(
                        post("/users/085a7443-279d-461a-b5ce-19499b6e9767/slots"), body);

        var resultAction = resultActionsResponse.andReturn();
        validateStatusAndHeaderFailed(resultActionsResponse, BAD_REQUEST.value());

        ProblemDetail result =
                mapper.readValue(
                        resultAction.getResponse().getContentAsString(), ProblemDetail.class);
        Assertions.assertNotNull(result);
    }

    @Test
    void shouldDeleteSlot() throws Exception {

        var resultActionsResponse =
                executeRequest(
                        delete(
                                "/users/085a7443-279d-461a-b5ce-19499b6e9767/slots/085a7443-279d-461a-b5ce-19499b6e9767"));
        var resultAction = resultActionsResponse.andReturn();
        resultActionsResponse.andExpect(status().is(NO_CONTENT.value()));
        Assertions.assertNotNull(resultAction);
    }
}
