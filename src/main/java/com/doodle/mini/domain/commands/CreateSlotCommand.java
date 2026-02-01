package com.doodle.mini.domain.commands;

import java.time.Instant;

import com.doodle.mini.domain.entities.Slot;
import com.doodle.mini.domain.exceptions.InvalidSlotException;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.domain.vo.SlotStatus;
import com.fasterxml.uuid.Generators;

public record CreateSlotCommand(ID userId, Instant startTime, Instant endTime) {

    public Slot createSlot(ID calendarId) {
        checks();
        return Slot.builder()
                .id(ID.getId(Generators.timeBasedEpochGenerator().generate()))
                .startTime(startTime)
                .endTime(endTime)
                .status(SlotStatus.FREE)
                .calendarId(calendarId)
                .build();
    }

    public void checks() {
        if (endTime.isBefore(startTime) || endTime.equals(startTime)) {
            throw new InvalidSlotException("start time must be before end time");
        }
    }
}
