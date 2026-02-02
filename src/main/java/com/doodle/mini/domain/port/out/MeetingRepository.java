package com.doodle.mini.domain.port.out;

import java.util.Optional;

import com.doodle.mini.domain.commands.DeleteMeetingCommand;
import com.doodle.mini.domain.entities.Meeting;
import com.doodle.mini.domain.vo.ID;

public interface MeetingRepository {

    Optional<Meeting> findById(ID id);

    Meeting save(Meeting meeting);

    void delete(DeleteMeetingCommand command);
}
