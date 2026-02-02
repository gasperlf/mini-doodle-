package com.doodle.mini.infrastructure.in.resources;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.doodle.mini.domain.commands.CreateMeetingCommand;
import com.doodle.mini.domain.entities.Meeting;
import com.doodle.mini.domain.port.in.MeetingService;
import com.doodle.mini.infrastructure.in.dto.request.CreateMeetingRequest;
import com.doodle.mini.infrastructure.in.dto.response.MeetingResponse;
import com.doodle.mini.infrastructure.in.mappers.MeetingMapper;

import jakarta.transaction.Transactional;

@RestController
public class MeetingResource implements MeetingApi {

    private final MeetingService meetingService;
    private final MeetingMapper meetingMapper;

    public MeetingResource(MeetingService meetingService, MeetingMapper meetingMapper) {
        this.meetingService = meetingService;
        this.meetingMapper = meetingMapper;
    }

    @Override
    @Transactional
    public ResponseEntity<MeetingResponse> createMeeting(
            UUID userId, UUID slotId, CreateMeetingRequest request) {
        CreateMeetingCommand createMeetingCommand =
                meetingMapper.toCreateMeetingCommand(userId, slotId, request);
        Meeting meeting = meetingService.createMeeting(createMeetingCommand);
        MeetingResponse meetingResponse = meetingMapper.toMeetingResponse(meeting);
        return ResponseEntity.status(HttpStatus.CREATED).body(meetingResponse);
    }
}
