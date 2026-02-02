package com.doodle.mini.domain.commands;

import com.doodle.mini.domain.vo.ID;

public record DeleteMeetingCommand(ID userId, ID slotId) {}
