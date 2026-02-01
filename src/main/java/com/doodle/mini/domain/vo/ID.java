package com.doodle.mini.domain.vo;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Setter;

@Setter
@AllArgsConstructor
public class ID {

    private String value;

    public static ID getId(UUID id) {
        return new ID(id.toString());
    }

    public UUID getValue() {
        return UUID.fromString(value);
    }
}
