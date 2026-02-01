package com.doodle.mini.infrastructure.out.adapters;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.doodle.mini.domain.entities.Calendar;
import com.doodle.mini.domain.port.out.CalendarRepository;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.infrastructure.out.mappers.CalendarMapperPersistence;
import com.doodle.mini.infrastructure.out.persistence.repositories.CalendarJpaRepository;

@Component
public class CalendarAdapter implements CalendarRepository {

    private final CalendarJpaRepository calendarJpaRepository;
    private final CalendarMapperPersistence calendarMapperPersistence;

    public CalendarAdapter(
            CalendarJpaRepository calendarJpaRepository,
            CalendarMapperPersistence calendarMapperPersistence) {
        this.calendarJpaRepository = calendarJpaRepository;
        this.calendarMapperPersistence = calendarMapperPersistence;
    }

    @Override
    public Optional<Calendar> findCalendarByUserId(ID userId) {
        return calendarJpaRepository
                .findByUserId(userId.getValue())
                .map(calendarMapperPersistence::toCalendar);
    }
}
