package com.doodle.mini.infrastructure.in.resources;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.doodle.mini.infrastructure.in.dto.request.CreateSlotRequest;
import com.doodle.mini.infrastructure.in.dto.response.SlotResponse;

import jakarta.validation.Valid;

@RequestMapping("/users")
public interface SlotApi {

    @PostMapping(
            value = "/{userId}/slots",
            produces = {"application/json", "application/problem+json"},
            consumes = {"application/json"})
    ResponseEntity<SlotResponse> deleteSlot(
            @PathVariable UUID userId, @Valid @RequestBody CreateSlotRequest createSlotRequest);

    @DeleteMapping(
            value = "/{userId}/slots/{slotId}",
            produces = {"application/json"})
    ResponseEntity<Void> deleteSlot(@PathVariable UUID userId, @PathVariable UUID slotId);
}
