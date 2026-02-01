package com.doodle.mini.infrastructure.out.adapters;

import org.springframework.stereotype.Component;

import com.doodle.mini.domain.commands.DeleteSlotCommand;
import com.doodle.mini.domain.entities.Slot;
import com.doodle.mini.domain.port.out.SlotRepository;
import com.doodle.mini.domain.vo.SlotRange;
import com.doodle.mini.infrastructure.out.mappers.SlotMapperPersistence;
import com.doodle.mini.infrastructure.out.persistence.entities.SlotEntity;
import com.doodle.mini.infrastructure.out.persistence.repositories.CalendarJpaRepository;
import com.doodle.mini.infrastructure.out.persistence.repositories.SlotJpaRepository;

@Component
public class SlotAdapter implements SlotRepository {

    private final SlotJpaRepository slotJpaRepository;
    private final SlotMapperPersistence slotMapperPersistence;
    private final CalendarJpaRepository calendarJpaRepository;

    public SlotAdapter(
            SlotJpaRepository slotJpaRepository,
            SlotMapperPersistence slotMapperPersistence,
            CalendarJpaRepository calendarJpaRepository) {
        this.slotJpaRepository = slotJpaRepository;
        this.slotMapperPersistence = slotMapperPersistence;
        this.calendarJpaRepository = calendarJpaRepository;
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

    @Override
    public void deleteSlot(DeleteSlotCommand deleteSlotCommand) {

        calendarJpaRepository
                .findByUserId(deleteSlotCommand.userId().getValue())
                .ifPresent(
                        entity ->
                                slotJpaRepository.deleteByCalendarIdAndId(
                                        entity.getId(), deleteSlotCommand.slotId().getValue()));
    }
}
