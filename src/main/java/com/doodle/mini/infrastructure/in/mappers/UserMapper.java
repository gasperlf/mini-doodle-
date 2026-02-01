package com.doodle.mini.infrastructure.in.mappers;

import org.springframework.stereotype.Component;

import com.doodle.mini.domain.commands.CreateUserCommand;
import com.doodle.mini.domain.entities.User;
import com.doodle.mini.infrastructure.in.dto.request.CreateUserRequest;
import com.doodle.mini.infrastructure.in.dto.response.UserResponse;

@Component
public class UserMapper {

    public CreateUserCommand createUserRequestMapToCreateUserCommand(
            CreateUserRequest createUserRequest) {
        return new CreateUserCommand(
                createUserRequest.getEmail(),
                createUserRequest.getName(),
                createUserRequest.getLastname());
    }

    public UserResponse createUserResponseMapToUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId().getValue())
                .email(user.getEmail())
                .name(user.getName())
                .lastName(user.getLastname())
                .build();
    }
}
