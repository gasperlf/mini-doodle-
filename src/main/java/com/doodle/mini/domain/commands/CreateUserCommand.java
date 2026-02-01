package com.doodle.mini.domain.commands;

import java.util.UUID;

import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.vo.ID;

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
