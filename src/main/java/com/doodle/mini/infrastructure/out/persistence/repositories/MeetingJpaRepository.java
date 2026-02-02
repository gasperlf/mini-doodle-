package com.doodle.mini.infrastructure.out.persistence.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.doodle.mini.infrastructure.out.persistence.entities.MeetingEntity;

@Repository
public interface MeetingJpaRepository extends JpaRepository<MeetingEntity, UUID> {

    Optional<MeetingEntity> findByUserIdAndSlotId(UUID userId, UUID slotId);
}
