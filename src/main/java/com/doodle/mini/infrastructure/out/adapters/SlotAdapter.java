package com.doodle.mini.infrastructure.out.adapters;

import org.springframework.stereotype.Component;

import com.doodle.mini.domain.entities.Slot;
import com.doodle.mini.domain.port.out.SlotRepository;
import com.doodle.mini.domain.vo.SlotRange;
import com.doodle.mini.infrastructure.out.mappers.SlotMapperPersistence;
import com.doodle.mini.infrastructure.out.persistence.entities.SlotEntity;
import com.doodle.mini.infrastructure.out.persistence.repositories.SlotJpaRepository;

@Component
public class SlotAdapter implements SlotRepository {

    private final SlotJpaRepository slotJpaRepository;
    private final SlotMapperPersistence slotMapperPersistence;

    public SlotAdapter(
            SlotJpaRepository slotJpaRepository, SlotMapperPersistence slotMapperPersistence) {
        this.slotJpaRepository = slotJpaRepository;
        this.slotMapperPersistence = slotMapperPersistence;
    }

    @Override
    public Slot save(Slot slot) {
        SlotEntity slotEntity = slotMapperPersistence.toEntity(slot);
        SlotEntity persisted = slotJpaRepository.save(slotEntity);
        return slotMapperPersistence.mapToSlot(persisted);
    }

    @Override
    public boolean isOverlapping(SlotRange slotRange) {
        return slotJpaRepository.isOverlapping(
                slotRange.getCalendarId().getValue(), slotRange.getStart(), slotRange.getEnd());
    }
}
