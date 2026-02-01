package com.doodle.mini.domain.port.in;

import com.doodle.mini.domain.commands.CreateSlotCommand;
import com.doodle.mini.domain.commands.DeleteSlotCommand;
import com.doodle.mini.domain.entities.Slot;

public interface SlotService {

    Slot createSlot(CreateSlotCommand createSlotCommand);

    void deleteSlot(DeleteSlotCommand deleteSlotCommand);
}
