package com.doodle.mini.infrastructure.in.mappers;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.doodle.mini.domain.commands.CreateSlotCommand;
import com.doodle.mini.domain.entities.Slot;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.infrastructure.in.dto.request.CreateSlotRequest;
import com.doodle.mini.infrastructure.in.dto.response.SlotResponse;

@Component
public class SlotMapper {

    public CreateSlotCommand toCreateSlotRequest(UUID userId, CreateSlotRequest request) {
        return new CreateSlotCommand(
                ID.getId(userId), request.getStartTime(), request.getEndTime());
    }

    public SlotResponse toSlotResponse(Slot slot) {
        return SlotResponse.builder()
                .id(slot.getId().getValue())
                .startTime(slot.getStartTime())
                .endTime(slot.getEndTime())
                .status(slot.getStatus().name())
                .duration(slot.getDuration())
                .build();
    }
}
