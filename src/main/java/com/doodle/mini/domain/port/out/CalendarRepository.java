package com.doodle.mini.domain.port.out;

import java.util.Optional;

import com.doodle.mini.domain.entities.Calendar;
import com.doodle.mini.domain.vo.ID;

public interface CalendarRepository {

    Optional<Calendar> findCalendarByUserId(ID userId);
}
