package com.doodle.mini.application.services;

import com.doodle.mini.domain.commands.CreateSlotCommand;
import com.doodle.mini.domain.entities.Calendar;
import com.doodle.mini.domain.entities.Slot;
import com.doodle.mini.domain.exceptions.InvalidSlotException;
import com.doodle.mini.domain.exceptions.NotFoundResourceException;
import com.doodle.mini.domain.port.out.CalendarRepository;
import com.doodle.mini.domain.port.out.SlotRepository;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.domain.vo.SlotRange;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Incubating;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class SlotServiceImplTest {

    @InjectMocks
    SlotServiceImpl sut;
    @Mock
    SlotRepository slotRepository;
    @Mock
    CalendarRepository  calendarRepository;

    @Captor
    ArgumentCaptor<SlotRange> slotRangeArgumentCaptor;

    @Test
    void createSlot() throws Exception {

        //arrange
        CreateSlotCommand command = new CreateSlotCommand(ID.getId(UUID.randomUUID()),
                Instant.now(), Instant.now().plus(1, ChronoUnit.HOURS));

        Mockito.when(calendarRepository.findCalendarByUserId(Mockito.any(ID.class))).thenReturn(Optional.of( Calendar.builder().id(command.userId()).build()));
        Mockito.when(slotRepository.isOverlapping(Mockito.any(SlotRange.class))).thenReturn(false);
        Mockito.when(slotRepository.save(Mockito.any(Slot.class))).thenReturn(new Slot());

        //act
        Slot slot = sut.createSlot(command);

        //assert
        assertNotNull(slot);
        Mockito.verify(slotRepository, Mockito.times(1)).save(Mockito.any(Slot.class));
        Mockito.verify(calendarRepository, Mockito.times(1)).findCalendarByUserId(Mockito.any(ID.class));
        Mockito.verify(slotRepository, Mockito.times(1)).isOverlapping(Mockito.any(SlotRange.class));

    }

    @Test
    void createSlotInvalidCommand() throws Exception {

        Instant now = Instant.now();
        //arrange
        CreateSlotCommand command = new CreateSlotCommand(ID.getId(UUID.randomUUID()),
                now.plus(1, ChronoUnit.HOURS), now);

        //act
        InvalidSlotException exception =assertThrows(InvalidSlotException.class, ()-> sut.createSlot(command));

        //assert
        assertNotNull(exception);
        Mockito.verify(slotRepository, Mockito.times(0)).save(Mockito.any(Slot.class));
        Mockito.verify(calendarRepository, Mockito.times(0)).findCalendarByUserId(Mockito.any(ID.class));
        Mockito.verify(slotRepository, Mockito.times(0)).isOverlapping(Mockito.any(SlotRange.class));

    }

    @Test
    void createSlotNoCalendar() throws Exception {

        Instant now = Instant.now();
        //arrange
        CreateSlotCommand command = new CreateSlotCommand(ID.getId(UUID.randomUUID()),
                now, now.plus(1, ChronoUnit.HOURS));

        Mockito.when(calendarRepository.findCalendarByUserId(Mockito.any(ID.class))).thenReturn(Optional.empty());

        //act
        NotFoundResourceException exception =assertThrows(NotFoundResourceException.class, ()-> sut.createSlot(command));

        //assert
        assertNotNull(exception);
        Mockito.verify(slotRepository, Mockito.times(0)).save(Mockito.any(Slot.class));
        Mockito.verify(calendarRepository, Mockito.times(1)).findCalendarByUserId(Mockito.any(ID.class));
        Mockito.verify(slotRepository, Mockito.times(0)).isOverlapping(Mockito.any(SlotRange.class));

    }

    @Test
    void createSlotIsOverlapping() throws Exception {

        Instant now = Instant.now();
        //arrange
        CreateSlotCommand command = new CreateSlotCommand(ID.getId(UUID.randomUUID()),
                now, now.plus(1, ChronoUnit.HOURS));

        Mockito.when(calendarRepository.findCalendarByUserId(Mockito.any(ID.class))).thenReturn(Optional.of( Calendar.builder().id(command.userId()).build()));
        Mockito.when(slotRepository.isOverlapping(Mockito.any(SlotRange.class))).thenReturn(true);

        //act
        InvalidSlotException exception =assertThrows(InvalidSlotException.class, ()-> sut.createSlot(command));

        //assert
        assertNotNull(exception);
        Mockito.verify(slotRepository, Mockito.times(0)).save(Mockito.any(Slot.class));
        Mockito.verify(calendarRepository, Mockito.times(1)).findCalendarByUserId(Mockito.any(ID.class));
        Mockito.verify(slotRepository, Mockito.times(1)).isOverlapping(Mockito.any(SlotRange.class));

    }
}