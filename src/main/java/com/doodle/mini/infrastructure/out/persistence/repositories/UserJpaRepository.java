package com.doodle.mini.infrastructure.out.persistence.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.jspecify.annotations.NonNull;

import com.doodle.mini.infrastructure.out.persistence.entities.UserEntity;

@Repository
public interface UserJpaRepository extends JpaRepository<UserEntity, UUID> {

    Optional<UserEntity> findByEmail(@NonNull String email);

    boolean existsByEmail(@NonNull String email);

    boolean existsById(@NonNull UUID id);
}
