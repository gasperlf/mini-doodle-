package com.doodle.mini.infrastructure.out.mappers;

import org.springframework.stereotype.Component;

import com.doodle.mini.domain.entities.Calendar;
import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.infrastructure.out.persistence.entities.CalendarEntity;

@Component
public class CalendarMapperPersistence {

    public Calendar toCalendar(CalendarEntity calendarEntity) {
        return Calendar.builder()
                .id(ID.getId(calendarEntity.getId()))
                .user(User.builder().id(ID.getId(calendarEntity.getUserId())).build())
                .build();
    }
}
