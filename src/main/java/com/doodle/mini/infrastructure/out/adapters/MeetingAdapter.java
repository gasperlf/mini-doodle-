package com.doodle.mini.infrastructure.out.adapters;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.doodle.mini.domain.commands.DeleteMeetingCommand;
import com.doodle.mini.domain.entities.Meeting;
import com.doodle.mini.domain.port.out.MeetingRepository;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.infrastructure.out.mappers.MeetingMapperPersistence;
import com.doodle.mini.infrastructure.out.mappers.ParticipantMapperPersistence;
import com.doodle.mini.infrastructure.out.persistence.entities.MeetingEntity;
import com.doodle.mini.infrastructure.out.persistence.entities.MeetingParticipantEntity;
import com.doodle.mini.infrastructure.out.persistence.repositories.MeetingJpaRepository;
import com.doodle.mini.infrastructure.out.persistence.repositories.MeetingParticipantJpaRepository;

@Component
public class MeetingAdapter implements MeetingRepository {

    private final MeetingJpaRepository meetingJpaRepository;
    private final MeetingMapperPersistence meetingMapperPersistence;
    private final MeetingParticipantJpaRepository meetingParticipantJpaRepository;
    private final ParticipantMapperPersistence participantMapperPersistence;

    public MeetingAdapter(
            MeetingJpaRepository meetingJpaRepository,
            MeetingMapperPersistence meetingMapperPersistence,
            MeetingParticipantJpaRepository meetingParticipantJpaRepository,
            ParticipantMapperPersistence participantMapperPersistence) {
        this.meetingJpaRepository = meetingJpaRepository;
        this.meetingMapperPersistence = meetingMapperPersistence;
        this.meetingParticipantJpaRepository = meetingParticipantJpaRepository;
        this.participantMapperPersistence = participantMapperPersistence;
    }

    @Override
    public Optional<Meeting> findById(ID id) {
        return meetingJpaRepository
                .findById(id.getValue())
                .map(meetingMapperPersistence::toMeeting);
    }

    @Override
    public Meeting save(Meeting meeting) {
        MeetingEntity meetingEntity = meetingMapperPersistence.toMeetingEntity(meeting);
        MeetingEntity persisted = meetingJpaRepository.save(meetingEntity);

        List<MeetingParticipantEntity> entities =
                meeting.getMeetingParticipants().stream()
                        .map(
                                participant ->
                                        participantMapperPersistence.toEntity(
                                                participant, persisted.getId()))
                        .toList();

        List<MeetingParticipantEntity> meetingParticipantEntities =
                meetingParticipantJpaRepository.saveAll(entities);

        Meeting meetingPersisted = meetingMapperPersistence.toMeeting(persisted);
        meetingPersisted.setMeetingParticipants(
                participantMapperPersistence.toMeetingParticipants(meetingParticipantEntities));
        return meetingPersisted;
    }

    @Override
    public void delete(DeleteMeetingCommand command) {
        Optional<MeetingEntity> byUserIdAndSlotId =
                meetingJpaRepository.findByUserIdAndSlotId(
                        command.userId().getValue(), command.slotId().getValue());
        if (byUserIdAndSlotId.isPresent()) {
            meetingParticipantJpaRepository.deleteById(byUserIdAndSlotId.get().getId());
            meetingJpaRepository.deleteById(byUserIdAndSlotId.get().getId());
        }
    }
}
