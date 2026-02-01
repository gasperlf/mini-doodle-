package com.doodle.mini.infrastructure.out.persistence.repositories;

import com.doodle.mini.infrastructure.out.persistence.entities.UserEntity;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserJpaRepository extends JpaRepository<UserEntity, UUID> {

    Optional<UserEntity> findByEmail(@NonNull String email);
}
