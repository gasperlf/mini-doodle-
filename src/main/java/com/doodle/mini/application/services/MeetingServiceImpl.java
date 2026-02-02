package com.doodle.mini.application.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.doodle.mini.domain.commands.CreateMeetingCommand;
import com.doodle.mini.domain.entities.Meeting;
import com.doodle.mini.domain.entities.MeetingParticipant;
import com.doodle.mini.domain.entities.Slot;
import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.exceptions.InvalidParticipantMeeting;
import com.doodle.mini.domain.exceptions.InvalidParticipantMeetingException;
import com.doodle.mini.domain.exceptions.NotFoundResourceException;
import com.doodle.mini.domain.port.in.MeetingService;
import com.doodle.mini.domain.port.out.MeetingRepository;
import com.doodle.mini.domain.port.out.SlotRepository;
import com.doodle.mini.domain.port.out.UserRepository;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.domain.vo.SlotStatus;

@Service
public class MeetingServiceImpl implements MeetingService {

    private final SlotRepository slotRepository;
    private final UserRepository userRepository;
    private final MeetingRepository meetingRepository;

    public MeetingServiceImpl(
            SlotRepository slotRepository,
            UserRepository userRepository,
            MeetingRepository meetingRepository) {
        this.slotRepository = slotRepository;
        this.userRepository = userRepository;
        this.meetingRepository = meetingRepository;
    }

    @Override
    public Meeting createMeeting(CreateMeetingCommand command) {

        // check if slot still FREE
        Slot slot =
                slotRepository
                        .findById(command.slotId())
                        .filter(Slot::isFree)
                        .orElseThrow(
                                () ->
                                        new NotFoundResourceException(
                                                "Slot not found or no available"));

        // check if valid user can organize meeting
        if (!userRepository.existUser(command.userId())) {
            throw new NotFoundResourceException("User cannot organized this meeting");
        }

        // check all participants
        List<InvalidParticipantMeeting> errs = new ArrayList<>();
        for (ID id : command.participantsIds()) {
            boolean existParticipant = userRepository.existUser(id);
            if (!existParticipant) {
                errs.add(new InvalidParticipantMeeting(id));
            }
        }

        if (!errs.isEmpty()) {
            throw new InvalidParticipantMeetingException(
                    "Participant cannot be added to the meeting", errs);
        }

        Meeting meeting = command.createMeeting();
        Meeting saved = meetingRepository.save(meeting);

        // update status of slot
        slot.setStatus(SlotStatus.BUSY);
        slotRepository.update(slot);

        for (MeetingParticipant meetingParticipant : saved.getMeetingParticipants()) {
            userRepository
                    .findById(meetingParticipant.getUser().getId())
                    .ifPresent(
                            user -> {
                                meetingParticipant.setUser(
                                        User.builder()
                                                .name(user.getName())
                                                .id(user.getId())
                                                .lastname(user.getLastname())
                                                .email(user.getEmail())
                                                .build());
                            });
        }

        return saved;
    }
}
