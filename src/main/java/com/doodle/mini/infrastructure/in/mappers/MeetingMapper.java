package com.doodle.mini.infrastructure.in.mappers;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.doodle.mini.domain.commands.CreateMeetingCommand;
import com.doodle.mini.domain.entities.Meeting;
import com.doodle.mini.domain.entities.MeetingParticipant;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.infrastructure.in.dto.request.CreateMeetingRequest;
import com.doodle.mini.infrastructure.in.dto.response.MeetingResponse;

@Component
public class MeetingMapper {

    public CreateMeetingCommand toCreateMeetingCommand(
            UUID userId, UUID slotId, CreateMeetingRequest request) {
        return new CreateMeetingCommand(
                ID.getId(userId),
                ID.getId(slotId),
                request.getTitle(),
                request.getDescription(),
                request.getParticipantsIds().stream().map(ID::getId).toList());
    }

    public MeetingResponse toMeetingResponse(Meeting meeting) {
        return MeetingResponse.builder()
                .id(meeting.getId().getValue())
                .title(meeting.getTitle())
                .description(meeting.getDescription())
                .participants(toParticipantsResponse(meeting.getMeetingParticipants()))
                .build();
    }

    private List<MeetingResponse.ParticipantResponse> toParticipantsResponse(
            List<MeetingParticipant> participants) {
        return participants.stream().map(this::toParticipantResponse).toList();
    }

    private MeetingResponse.ParticipantResponse toParticipantResponse(
            MeetingParticipant participant) {
        if (participant == null
                || participant.getUser() == null
                || participant.getUser().getId() == null) {
            return MeetingResponse.ParticipantResponse.builder().build();
        }

        return MeetingResponse.ParticipantResponse.builder()
                .id(participant.getUser().getId().getValue())
                .name(participant.getUser().getName())
                .lastname(participant.getUser().getLastname())
                .email(participant.getUser().getEmail())
                .build();
    }
}
