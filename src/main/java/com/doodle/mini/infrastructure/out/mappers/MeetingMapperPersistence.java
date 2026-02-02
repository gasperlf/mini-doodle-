package com.doodle.mini.infrastructure.out.mappers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.doodle.mini.domain.entities.Meeting;
import com.doodle.mini.domain.entities.MeetingParticipant;
import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.infrastructure.out.persistence.entities.MeetingEntity;
import com.doodle.mini.infrastructure.out.persistence.entities.MeetingParticipantEntity;
import com.doodle.mini.infrastructure.out.persistence.entities.UserEntity;

@Component
public class MeetingMapperPersistence {

    public MeetingEntity toMeetingEntity(Meeting meeting) {
        MeetingEntity meetingEntity = new MeetingEntity();
        meetingEntity.setId(meeting.getId().getValue());
        meetingEntity.setTitle(meeting.getTitle());
        meetingEntity.setDescription(meeting.getDescription());
        meetingEntity.setSlotId(meeting.getSlotId().getValue());
        meetingEntity.setUserId(meeting.getUser().getId().getValue());
        return meetingEntity;
    }

    public Meeting toMeeting(MeetingEntity meetingEntity) {
        return Meeting.builder()
                .id(ID.getId(meetingEntity.getId()))
                .title(meetingEntity.getTitle())
                .description(meetingEntity.getDescription())
                .user(toUser(meetingEntity.getUser()))
                .slotId(ID.getId(meetingEntity.getSlotId()))
                .meetingParticipants(toMeetingParticipants(meetingEntity.getParticipants()))
                .build();
    }

    private List<MeetingParticipant> toMeetingParticipants(
            List<MeetingParticipantEntity> meetingParticipantEntities) {

        if (meetingParticipantEntities == null) {
            return new ArrayList<>();
        }

        return meetingParticipantEntities.stream().map(this::toMeetingParticipant).toList();
    }

    private MeetingParticipant toMeetingParticipant(MeetingParticipantEntity entity) {
        return MeetingParticipant.builder()
                .id(ID.getId(entity.getId()))
                .user(toUser(entity.getUser()))
                .meetingId(ID.getId(entity.getMeetingId()))
                .build();
    }

    private User toUser(UserEntity userEntity) {
        if (userEntity == null) {
            return User.builder().build();
        }
        return User.builder()
                .id(ID.getId(userEntity.getId()))
                .name(userEntity.getName())
                .email(userEntity.getEmail())
                .lastname(userEntity.getLastname())
                .build();
    }
}
