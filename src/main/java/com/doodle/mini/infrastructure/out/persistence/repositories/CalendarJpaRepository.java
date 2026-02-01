package com.doodle.mini.infrastructure.out.persistence.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.doodle.mini.infrastructure.out.persistence.entities.CalendarEntity;

@Repository
public interface CalendarJpaRepository extends JpaRepository<CalendarEntity, UUID> {}
