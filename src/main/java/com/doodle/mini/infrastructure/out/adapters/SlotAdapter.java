package com.doodle.mini.infrastructure.out.adapters;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.doodle.mini.domain.commands.DeleteSlotCommand;
import com.doodle.mini.domain.entities.Slot;
import com.doodle.mini.domain.port.out.SlotRepository;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.domain.vo.SlotRange;
import com.doodle.mini.infrastructure.out.mappers.SlotMapperPersistence;
import com.doodle.mini.infrastructure.out.persistence.entities.SlotEntity;
import com.doodle.mini.infrastructure.out.persistence.repositories.CalendarJpaRepository;
import com.doodle.mini.infrastructure.out.persistence.repositories.MeetingJpaRepository;
import com.doodle.mini.infrastructure.out.persistence.repositories.MeetingParticipantJpaRepository;
import com.doodle.mini.infrastructure.out.persistence.repositories.SlotJpaRepository;

@Component
public class SlotAdapter implements SlotRepository {

    private final SlotJpaRepository slotJpaRepository;
    private final SlotMapperPersistence slotMapperPersistence;
    private final CalendarJpaRepository calendarJpaRepository;
    private final MeetingJpaRepository meetingJpaRepository;
    private final MeetingParticipantJpaRepository meetingParticipantJpaRepository;

    public SlotAdapter(
            SlotJpaRepository slotJpaRepository,
            SlotMapperPersistence slotMapperPersistence,
            CalendarJpaRepository calendarJpaRepository,
            MeetingJpaRepository meetingJpaRepository,
            MeetingParticipantJpaRepository meetingParticipantJpaRepository) {
        this.slotJpaRepository = slotJpaRepository;
        this.slotMapperPersistence = slotMapperPersistence;
        this.calendarJpaRepository = calendarJpaRepository;
        this.meetingJpaRepository = meetingJpaRepository;
        this.meetingParticipantJpaRepository = meetingParticipantJpaRepository;
    }

    @Override
    public Slot save(Slot slot) {
        SlotEntity slotEntity = slotMapperPersistence.toEntity(slot);
        SlotEntity persisted = slotJpaRepository.save(slotEntity);
        return slotMapperPersistence.mapToSlot(persisted);
    }

    @Override
    public Slot update(Slot slot) {
        SlotEntity slotEntity = slotJpaRepository.findById(slot.getId().getValue()).get();
        slotEntity.setEndDate(slot.getEndTime());
        slotEntity.setStartDate(slot.getStartTime());
        slotEntity.setStatus(slot.getStatus());
        slotEntity.setCalendarId(slot.getCalendarId().getValue());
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
                        entity -> {
                            slotJpaRepository.deleteByCalendarIdAndId(
                                    entity.getId(), deleteSlotCommand.slotId().getValue());
                        });
    }

    @Override
    public Optional<Slot> findById(ID id) {
        return slotJpaRepository.findById(id.getValue()).map(slotMapperPersistence::mapToSlot);
    }
}
