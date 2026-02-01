package com.doodle.mini.infrastructure.out.persistence.repositories;

import java.time.Instant;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.doodle.mini.infrastructure.out.persistence.entities.SlotEntity;

@Repository
public interface SlotJpaRepository extends JpaRepository<SlotEntity, UUID> {

    @Query(
            "select case when count(s) > 0 then true else false end"
                    + " from SlotEntity s "
                    + " where s.calendarId=:calendarId "
                    + " and s.startDate < :endDate AND s.endDate > :startDate")
    Boolean isOverlapping(
            @Param("calendarId") UUID calendarId,
            @Param("startDate") Instant startDate,
            @Param("endDate") Instant endDate);

    void deleteByCalendarIdAndId(UUID calendarId, UUID id);
}
