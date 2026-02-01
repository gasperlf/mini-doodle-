package com.doodle.mini.infrastructure.out.mappers;

import java.time.Duration;
import java.time.Instant;

import org.springframework.stereotype.Component;

import com.doodle.mini.domain.entities.Slot;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.infrastructure.out.persistence.entities.SlotEntity;

@Component
public class SlotMapperPersistence {

    public Slot mapToSlot(SlotEntity entity) {

        return Slot.builder()
                .id(ID.getId(entity.getId()))
                .startTime(entity.getStartDate())
                .endTime(entity.getEndDate())
                .calendarId(ID.getId(entity.getCalendarId()))
                .status(entity.getStatus())
                .duration(calculateDuration(entity.getStartDate(), entity.getEndDate()))
                .build();
    }

    private Long calculateDuration(Instant start, Instant end) {
        return Duration.between(start, end).toMinutes();
    }

    public SlotEntity toEntity(Slot slot) {
        SlotEntity slotEntity = new SlotEntity();
        slotEntity.setId(slot.getId().getValue());
        slotEntity.setStartDate(slot.getStartTime());
        slotEntity.setEndDate(slot.getEndTime());
        slotEntity.setCalendarId(slot.getCalendarId().getValue());
        slotEntity.setStatus(slot.getStatus());
        return slotEntity;
    }
}
