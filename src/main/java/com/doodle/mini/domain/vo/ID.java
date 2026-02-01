package com.doodle.mini.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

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
