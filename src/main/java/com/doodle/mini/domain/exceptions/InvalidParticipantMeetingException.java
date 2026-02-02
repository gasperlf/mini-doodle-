package com.doodle.mini.domain.exceptions;

import java.util.List;

public class InvalidParticipantMeetingException extends RuntimeException {

    private final List<InvalidParticipantMeeting> participantIds;

    public InvalidParticipantMeetingException(
            String message, List<InvalidParticipantMeeting> invalidParticipantMeetings) {
        super(message);
        this.participantIds = invalidParticipantMeetings;
    }
}
