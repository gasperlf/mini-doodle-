package com.doodle.mini.infrastructure.in.resources;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.doodle.mini.infrastructure.in.dto.request.CreateMeetingRequest;
import com.doodle.mini.infrastructure.in.dto.response.MeetingResponse;

import jakarta.validation.Valid;

@RequestMapping("/users")
public interface MeetingApi {

    @PostMapping(
            value = "/{userId}/slots/{slotId}/meeting",
            produces = {"application/json", "application/problem+json"},
            consumes = {"application/json"})
    ResponseEntity<MeetingResponse> createMeeting(
            @PathVariable UUID userId,
            @PathVariable UUID slotId,
            @Valid @RequestBody CreateMeetingRequest request);
}
