package com.doodle.mini.domain.entities;

import com.doodle.mini.domain.vo.ID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class User {

    private ID id;
    private String email;
    private String name;
    private String lastname;
}
