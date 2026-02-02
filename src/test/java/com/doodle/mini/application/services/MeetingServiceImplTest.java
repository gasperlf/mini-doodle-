package com.doodle.mini.application.services;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.doodle.mini.domain.commands.CreateMeetingCommand;
import com.doodle.mini.domain.entities.Meeting;
import com.doodle.mini.domain.entities.MeetingParticipant;
import com.doodle.mini.domain.entities.Slot;
import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.exceptions.NotFoundResourceException;
import com.doodle.mini.domain.port.out.MeetingRepository;
import com.doodle.mini.domain.port.out.SlotRepository;
import com.doodle.mini.domain.port.out.UserRepository;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.domain.vo.SlotStatus;

@ExtendWith(MockitoExtension.class)
class MeetingServiceImplTest {

    @InjectMocks MeetingServiceImpl sut;

    @Mock SlotRepository slotRepository;

    @Mock UserRepository userRepository;

    @Mock MeetingRepository meetingRepository;

    @Test
    void shouldCreateMeeting() {

        // arrange
        ID userId = new ID(UUID.randomUUID().toString());
        ID slotId = new ID(UUID.randomUUID().toString());
        ID participantId = new ID(UUID.randomUUID().toString());
        CreateMeetingCommand command =
                new CreateMeetingCommand(
                        userId, slotId, "title", "description", List.of(participantId));

        when(slotRepository.findById(any(ID.class)))
                .thenReturn(Optional.of(Slot.builder().id(slotId).status(SlotStatus.FREE).build()));

        when(userRepository.existUser(any(ID.class))).thenReturn(Boolean.TRUE);

        ID meetingId = new ID(UUID.randomUUID().toString());
        when(meetingRepository.save(any(Meeting.class)))
                .thenReturn(
                        Meeting.builder()
                                .id(meetingId)
                                .title("title")
                                .description("description")
                                .user(
                                        User.builder()
                                                .id(ID.getId(UUID.randomUUID()))
                                                .name("organizer name")
                                                .lastname("organizer lastname")
                                                .email("organizer@email.com")
                                                .build())
                                .meetingParticipants(
                                        List.of(
                                                MeetingParticipant.builder()
                                                        .id(ID.getId(UUID.randomUUID()))
                                                        .meetingId(meetingId)
                                                        .user(
                                                                User.builder()
                                                                        .name("participant name")
                                                                        .lastname(
                                                                                "participant"
                                                                                    + " lastname")
                                                                        .email(
                                                                                "participant@email.com")
                                                                        .build())
                                                        .build()))
                                .build());
        when(slotRepository.update(any(Slot.class))).thenReturn(Slot.builder().build());

        // act
        Meeting meeting = sut.createMeeting(command);

        // assert
        assertNotNull(meeting);
        assertEquals(meetingId, meeting.getId());
        assertEquals("title", meeting.getTitle());
        assertEquals("description", meeting.getDescription());

        Mockito.verify(slotRepository, Mockito.times(1)).findById(any(ID.class));
        Mockito.verify(userRepository, Mockito.times(2)).existUser(any(ID.class));
        Mockito.verify(meetingRepository, Mockito.times(1)).save(any(Meeting.class));
        Mockito.verify(slotRepository, Mockito.times(1)).update(any(Slot.class));
    }

    @Test
    void shouldCreateMeetingSlotBusy() {

        // arrange
        ID userId = new ID(UUID.randomUUID().toString());
        ID slotId = new ID(UUID.randomUUID().toString());
        ID participantId = new ID(UUID.randomUUID().toString());
        CreateMeetingCommand command =
                new CreateMeetingCommand(
                        userId, slotId, "title", "description", List.of(participantId));

        when(slotRepository.findById(any(ID.class)))
                .thenReturn(Optional.of(Slot.builder().id(slotId).status(SlotStatus.BUSY).build()));

        // act
        NotFoundResourceException exception =
                assertThrows(NotFoundResourceException.class, () -> sut.createMeeting(command));

        // assert
        assertNotNull(exception);
        assertEquals("Slot not found or no available", exception.getMessage());

        Mockito.verify(slotRepository, Mockito.times(1)).findById(any(ID.class));
        Mockito.verify(userRepository, Mockito.times(0)).existUser(any(ID.class));
        Mockito.verify(meetingRepository, Mockito.times(0)).save(any(Meeting.class));
        Mockito.verify(slotRepository, Mockito.times(0)).update(any(Slot.class));
    }
}
