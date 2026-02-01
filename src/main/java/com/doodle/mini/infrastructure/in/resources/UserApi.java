package com.doodle.mini.infrastructure.in.resources;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.doodle.mini.infrastructure.in.dto.request.CreateUserRequest;
import com.doodle.mini.infrastructure.in.dto.response.UserResponse;

import jakarta.validation.Valid;

@RequestMapping("/users")
public interface UserApi {

    @PostMapping(
            value = "",
            produces = {"application/json", "application/problem+json"},
            consumes = {"application/json"})
    ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody CreateUserRequest createUserRequest);
}
