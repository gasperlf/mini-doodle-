package com.doodle.mini.infrastructure.out.persistence.repositories;

import com.doodle.mini.infrastructure.out.persistence.entities.CalendarEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CalendarJpaRepository extends JpaRepository<CalendarEntity, UUID> {
}
