package com.doodle.mini.domain.entities;

import java.util.List;

import com.doodle.mini.domain.vo.ID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Meeting {

    private ID id;
    private ID slotId;
    private User user;
    private String title;
    private String description;
    private List<MeetingParticipant> meetingParticipants;
}
