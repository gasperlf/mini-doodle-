package com.doodle.mini.infrastructure.in.resources;

import java.util.UUID;

import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.doodle.mini.domain.commands.CreateSlotCommand;
import com.doodle.mini.domain.entities.Slot;
import com.doodle.mini.domain.port.in.SlotService;
import com.doodle.mini.infrastructure.in.dto.request.CreateSlotRequest;
import com.doodle.mini.infrastructure.in.dto.response.SlotResponse;
import com.doodle.mini.infrastructure.in.mappers.SlotMapper;

@RestController
public class SlotResource implements SlotApi {

    private final SlotService slotService;
    private final SlotMapper slotMapper;

    public SlotResource(SlotService slotService, SlotMapper slotMapper) {
        this.slotService = slotService;
        this.slotMapper = slotMapper;
    }

    @Override
    @Transactional
    public ResponseEntity<SlotResponse> createSlot(
            UUID userId, CreateSlotRequest createSlotRequest) {

        CreateSlotCommand createSlotCommand =
                slotMapper.toCreateSlotRequest(userId, createSlotRequest);
        Slot slot = slotService.createSlot(createSlotCommand);
        SlotResponse slotResponse = slotMapper.toSlotResponse(slot);
        return ResponseEntity.status(HttpStatus.CREATED).body(slotResponse);
    }
}
