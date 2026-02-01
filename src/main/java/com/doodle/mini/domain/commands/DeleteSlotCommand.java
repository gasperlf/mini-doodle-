package com.doodle.mini.domain.commands;

import com.doodle.mini.domain.vo.ID;

public record DeleteSlotCommand(ID userId, ID slotId) {}
