package com.doodle.mini.domain.commands;

import java.util.List;

import com.doodle.mini.domain.entities.Meeting;
import com.doodle.mini.domain.entities.MeetingParticipant;
import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.exceptions.InvalidDomainObjectException;
import com.doodle.mini.domain.vo.ID;
import com.fasterxml.uuid.Generators;

public record CreateMeetingCommand(
        ID userId, ID slotId, String title, String description, List<ID> participantsIds) {

    public Meeting createMeeting() {
        check();
        return Meeting.builder()
                .id(ID.getId(Generators.timeBasedEpochGenerator().generate()))
                .slotId(slotId)
                .title(title)
                .description(description)
                .meetingParticipants(participants())
                .user(User.builder().id(userId).build())
                .build();
    }

    private List<MeetingParticipant> participants() {
        return this.participantsIds.stream()
                .map(
                        id ->
                                MeetingParticipant.builder()
                                        .id(
                                                ID.getId(
                                                        Generators.timeBasedEpochGenerator()
                                                                .generate()))
                                        .user(User.builder().id(id).build())
                                        .build())
                .toList();
    }

    public void check() {

        if (title.length() > 500) {
            throw new InvalidDomainObjectException("Title length exceeds 1000");
        }

        if (description.length() > 1000) {
            throw new InvalidDomainObjectException("Description length exceeds 1000");
        }
    }
}
