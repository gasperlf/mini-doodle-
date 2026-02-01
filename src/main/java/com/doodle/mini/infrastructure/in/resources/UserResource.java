package com.doodle.mini.infrastructure.in.resources;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.doodle.mini.domain.commands.CreateUserCommand;
import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.port.in.UserService;
import com.doodle.mini.infrastructure.in.dto.request.CreateUserRequest;
import com.doodle.mini.infrastructure.in.dto.response.UserResponse;
import com.doodle.mini.infrastructure.in.mappers.UserMapper;

import jakarta.transaction.Transactional;

@RestController
public class UserResource implements UserApi {

    private final UserService userService;
    private final UserMapper userMapper;

    public UserResource(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @Override
    @Transactional
    public ResponseEntity<UserResponse> createUser(CreateUserRequest createUserRequest) {
        CreateUserCommand createUserCommand =
                userMapper.createUserRequestMapToCreateUserCommand(createUserRequest);
        User user = userService.createUser(createUserCommand);
        UserResponse userResponse = userMapper.createUserResponseMapToUserResponse(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(userResponse);
    }
}
