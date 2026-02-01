package com.doodle.mini.infrastructure.in.dto.response;

import java.time.Instant;
import java.util.UUID;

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
public class SlotResponse {

    private UUID id;
    private Instant startTime;
    private Instant endTime;
    private Long duration;
    private String status;
}
