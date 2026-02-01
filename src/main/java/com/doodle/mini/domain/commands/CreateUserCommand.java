package com.doodle.mini.domain.commands;

import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.vo.ID;

import java.util.UUID;

public record CreateUserCommand(String email, String name, String lastname) {

    public User createUser() {
        return User.builder()
                .id(ID.getId(UUID.randomUUID()))
                .email(email)
                .name(name)
                .lastname(lastname)
                .build();
    }
}
