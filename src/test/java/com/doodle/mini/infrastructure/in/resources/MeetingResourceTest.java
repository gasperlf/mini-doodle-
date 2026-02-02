package com.doodle.mini.infrastructure.in.resources;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.ProblemDetail;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.doodle.mini.domain.commands.CreateMeetingCommand;
import com.doodle.mini.domain.entities.Meeting;
import com.doodle.mini.domain.entities.MeetingParticipant;
import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.exceptions.NotFoundResourceException;
import com.doodle.mini.domain.port.in.MeetingService;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.infrastructure.in.dto.request.CreateMeetingRequest;
import com.doodle.mini.infrastructure.in.dto.response.MeetingResponse;
import com.doodle.mini.infrastructure.in.mappers.MeetingMapper;

@WebMvcTest(MeetingResource.class)
@Import({MeetingMapper.class})
class MeetingResourceTest extends AbstractWebMvcTest {

    @MockitoBean MeetingService meetingService;

    @Autowired MeetingMapper meetingMapper;

    @Test
    void shouldCreateMeeting() throws Exception {
        // arrange

        ID meetingId = new ID(UUID.randomUUID().toString());
        when(meetingService.createMeeting(any(CreateMeetingCommand.class)))
                .thenReturn(
                        Meeting.builder()
                                .id(meetingId)
                                .title("title")
                                .description("description")
                                .user(
                                        User.builder()
                                                .id(ID.getId(UUID.randomUUID()))
                                                .name("organizer name")
                                                .lastname("organizer lastname")
                                                .email("organizer@email.com")
                                                .build())
                                .meetingParticipants(
                                        List.of(
                                                MeetingParticipant.builder()
                                                        .id(ID.getId(UUID.randomUUID()))
                                                        .meetingId(meetingId)
                                                        .user(
                                                                User.builder()
                                                                        .id(
                                                                                ID.getId(
                                                                                        UUID
                                                                                                .randomUUID()))
                                                                        .name("participant name")
                                                                        .lastname(
                                                                                "participant"
                                                                                    + " lastname")
                                                                        .email(
                                                                                "participant@email.com")
                                                                        .build())
                                                        .build()))
                                .build());

        CreateMeetingRequest createMeetingRequest =
                CreateMeetingRequest.builder()
                        .title("title")
                        .description("description")
                        .participantsIds(List.of(UUID.randomUUID()))
                        .build();

        final String body = mapper.writeValueAsString(createMeetingRequest);

        var resultActionsResponse =
                executeRequestWithBody(
                        post(
                                "/users/085a7443-279d-461a-b5ce-19499b6e9767/slots/085a7443-279d-461a-b5ce-19499b6e9769/meeting"),
                        body);

        var resultAction = resultActionsResponse.andReturn();
        validateStatusAndHeaders(resultActionsResponse, CREATED.value());

        MeetingResponse result =
                mapper.readValue(
                        resultAction.getResponse().getContentAsString(), MeetingResponse.class);
        Assertions.assertNotNull(result);
        Assertions.assertNotNull(result.getId());
        Assertions.assertNotNull(result.getTitle());
        Assertions.assertNotNull(result.getDescription());
        Assertions.assertNotNull(result.getParticipants());
    }

    @Test
    void shouldCreateMeetingBadRequest() throws Exception {
        // arrange

        when(meetingService.createMeeting(any(CreateMeetingCommand.class)))
                .thenThrow(new NotFoundResourceException("message"));

        CreateMeetingRequest createMeetingRequest =
                CreateMeetingRequest.builder()
                        .title("title")
                        .description("description")
                        .participantsIds(List.of(UUID.randomUUID()))
                        .build();

        final String body = mapper.writeValueAsString(createMeetingRequest);

        var resultActionsResponse =
                executeRequestWithBody(
                        post(
                                "/users/085a7443-279d-461a-b5ce-19499b6e9767/slots/085a7443-279d-461a-b5ce-19499b6e9769/meeting"),
                        body);

        var resultAction = resultActionsResponse.andReturn();
        validateStatusAndHeaderFailed(resultActionsResponse, BAD_REQUEST.value());

        ProblemDetail result =
                mapper.readValue(
                        resultAction.getResponse().getContentAsString(), ProblemDetail.class);
        Assertions.assertNotNull(result);
    }
}
