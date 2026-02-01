package com.doodle.mini.infrastructure.in.resources;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.ProblemDetail;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.doodle.mini.domain.commands.CreateUserCommand;
import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.exceptions.FoundResourceException;
import com.doodle.mini.domain.port.in.UserService;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.infrastructure.in.dto.request.CreateUserRequest;
import com.doodle.mini.infrastructure.in.dto.response.UserResponse;
import com.doodle.mini.infrastructure.in.mappers.UserMapper;

@WebMvcTest(UserResource.class)
@Import({UserMapper.class})
class UserResourceTest extends AbstractWebMvcTest {

    @MockitoBean UserService userService;

    @Autowired UserMapper userMapper;

    @Test
    void shouldCreateUser() throws Exception {
        // arrange

        when(userService.createUser(any(CreateUserCommand.class)))
                .thenReturn(
                        User.builder()
                                .id(ID.getId(UUID.randomUUID()))
                                .name("name")
                                .email("email@Server.com")
                                .lastname("lastname")
                                .build());

        CreateUserRequest createUserRequest =
                CreateUserRequest.builder()
                        .email("email@server.com")
                        .name("name")
                        .lastname("lastname")
                        .build();

        final String body = mapper.writeValueAsString(createUserRequest);

        var resultActionsResponse = executeRequestWithBody(post("/users"), body);

        var resultAction = resultActionsResponse.andReturn();
        validateStatusAndHeaders(resultActionsResponse, CREATED.value());

        UserResponse result =
                mapper.readValue(
                        resultAction.getResponse().getContentAsString(), UserResponse.class);
        Assertions.assertNotNull(result);
    }

    @Test
    void shouldCreateUserBadRequest() throws Exception {
        // arrange

        when(userService.createUser(any(CreateUserCommand.class)))
                .thenThrow(new FoundResourceException("message"));

        CreateUserRequest createUserRequest =
                CreateUserRequest.builder()
                        .email("email@server.com")
                        .name("name")
                        .lastname("lastname")
                        .build();

        final String body = mapper.writeValueAsString(createUserRequest);

        var resultActionsResponse = executeRequestWithBody(post("/users"), body);

        var resultAction = resultActionsResponse.andReturn();
        validateStatusAndHeaderFailed(resultActionsResponse, BAD_REQUEST.value());

        ProblemDetail result =
                mapper.readValue(
                        resultAction.getResponse().getContentAsString(), ProblemDetail.class);
        Assertions.assertNotNull(result);
    }
}
