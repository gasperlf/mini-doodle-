package com.doodle.mini.domain.port.in;

import com.doodle.mini.domain.commands.CreateMeetingCommand;
import com.doodle.mini.domain.entities.Meeting;

public interface MeetingService {

    /**
     * Create a meeting
     *
     * @param command intent create a meeting
     * @return meeting created
     */
    Meeting createMeeting(CreateMeetingCommand command);
}
