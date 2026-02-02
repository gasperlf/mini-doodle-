package com.doodle.mini.domain.port.out;

import java.util.Optional;

import com.doodle.mini.domain.commands.DeleteSlotCommand;
import com.doodle.mini.domain.entities.Slot;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.domain.vo.SlotRange;

public interface SlotRepository {

    Slot save(Slot slot);

    Slot update(Slot slot);

    boolean isOverlapping(SlotRange slotRange);

    void deleteSlot(DeleteSlotCommand deleteSlotCommand);

    Optional<Slot> findById(ID id);
}
