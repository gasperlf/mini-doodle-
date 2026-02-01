package com.doodle.mini.domain.entities;

import com.doodle.mini.domain.vo.ID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class Calendar {

    private ID id;
    private User user;
}
