package com.doodle.mini.domain.port.out;

import com.doodle.mini.domain.entities.Slot;
import com.doodle.mini.domain.vo.SlotRange;

public interface SlotRepository {

    Slot save(Slot slot);

    boolean isOverlapping(SlotRange slotRange);
}
