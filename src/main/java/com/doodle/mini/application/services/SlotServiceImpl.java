package com.doodle.mini.application.services;

import org.springframework.stereotype.Service;

import com.doodle.mini.domain.commands.CreateSlotCommand;
import com.doodle.mini.domain.commands.DeleteMeetingCommand;
import com.doodle.mini.domain.commands.DeleteSlotCommand;
import com.doodle.mini.domain.entities.Calendar;
import com.doodle.mini.domain.entities.Slot;
import com.doodle.mini.domain.exceptions.InvalidSlotException;
import com.doodle.mini.domain.exceptions.NotFoundResourceException;
import com.doodle.mini.domain.port.in.SlotService;
import com.doodle.mini.domain.port.out.CalendarRepository;
import com.doodle.mini.domain.port.out.MeetingRepository;
import com.doodle.mini.domain.port.out.SlotRepository;
import com.doodle.mini.domain.vo.SlotRange;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class SlotServiceImpl implements SlotService {

    private final CalendarRepository calendarRepository;
    private final SlotRepository slotRepository;
    private final MeetingRepository meetingRepository;

    public SlotServiceImpl(
            CalendarRepository calendarRepository,
            SlotRepository slotRepository,
            MeetingRepository meetingRepository) {
        this.calendarRepository = calendarRepository;
        this.slotRepository = slotRepository;
        this.meetingRepository = meetingRepository;
    }

    @Override
    public Slot createSlot(CreateSlotCommand createSlotCommand) {

        // check if
        createSlotCommand.checks();

        // validate if user has a calendar
        Calendar calendar =
                calendarRepository
                        .findCalendarByUserId(createSlotCommand.userId())
                        .orElseThrow(
                                () -> new NotFoundResourceException("User dont have a calendar"));

        // check is valid
        SlotRange slotRange =
                SlotRange.builder()
                        .calendarId(calendar.getId())
                        .start(createSlotCommand.startTime())
                        .end(createSlotCommand.endTime())
                        .build();

        if (slotRepository.isOverlapping(slotRange)) {
            throw new InvalidSlotException("Slot is overlapping");
        }

        Slot slot = createSlotCommand.createSlot(calendar.getId());
        Slot persisted = slotRepository.save(slot);

        log.info(
                "Created slot with slot id {}, start at {} and end at {}",
                persisted.getId(),
                persisted.getStartTime(),
                persisted.getEndTime());

        return persisted;
    }

    @Override
    public void deleteSlot(DeleteSlotCommand command) {
        DeleteMeetingCommand deleteMeetingCommand =
                new DeleteMeetingCommand(command.userId(), command.slotId());
        meetingRepository.delete(deleteMeetingCommand);
        slotRepository.deleteSlot(command);
    }
}
