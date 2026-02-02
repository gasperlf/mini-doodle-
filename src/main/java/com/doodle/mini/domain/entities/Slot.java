package com.doodle.mini.domain.entities;

import java.time.Instant;

import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.domain.vo.SlotStatus;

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
public class Slot {

    private ID id;
    private Instant startTime;
    private Instant endTime;
    private Long duration;
    private SlotStatus status;
    private ID calendarId;

    public boolean isFree() {
        return status == SlotStatus.FREE;
    }

    public boolean isBusy() {
        return status == SlotStatus.BUSY;
    }
}
