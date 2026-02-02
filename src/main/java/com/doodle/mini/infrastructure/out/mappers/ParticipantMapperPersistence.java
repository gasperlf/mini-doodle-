package com.doodle.mini.infrastructure.out.mappers;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.doodle.mini.domain.entities.MeetingParticipant;
import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.infrastructure.out.persistence.entities.MeetingParticipantEntity;
import com.doodle.mini.infrastructure.out.persistence.entities.UserEntity;

@Component
public class ParticipantMapperPersistence {

    public MeetingParticipantEntity toEntity(
            MeetingParticipant meetingParticipant, UUID meetingId) {
        MeetingParticipantEntity meetingParticipantEntity = new MeetingParticipantEntity();
        meetingParticipantEntity.setId(meetingParticipant.getId().getValue());
        meetingParticipantEntity.setMeetingId(meetingId);
        meetingParticipantEntity.setUserId(meetingParticipant.getUser().getId().getValue());
        return meetingParticipantEntity;
    }

    public List<MeetingParticipant> toMeetingParticipants(
            List<MeetingParticipantEntity> meetingParticipantEntities) {
        return meetingParticipantEntities.stream().map(this::toMeetingParticipant).toList();
    }

    public MeetingParticipant toMeetingParticipant(MeetingParticipantEntity entity) {
        return MeetingParticipant.builder()
                .id(ID.getId(entity.getId()))
                .user(toUser(entity.getUser(), entity.getUserId()))
                .meetingId(ID.getId(entity.getMeetingId()))
                .build();
    }

    private User toUser(UserEntity userEntity, UUID userId) {
        if (userEntity == null) {
            return User.builder().id(ID.getId(userId)).build();
        }
        return User.builder()
                .id(ID.getId(userEntity.getId()))
                .name(userEntity.getName())
                .email(userEntity.getEmail())
                .lastname(userEntity.getLastname())
                .build();
    }
}
