package com.doodle.mini.infrastructure.out.adapters;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Component;

import org.jspecify.annotations.NonNull;

import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.port.out.UserRepository;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.infrastructure.out.mappers.UserMapperPersistence;
import com.doodle.mini.infrastructure.out.persistence.entities.CalendarEntity;
import com.doodle.mini.infrastructure.out.persistence.entities.UserEntity;
import com.doodle.mini.infrastructure.out.persistence.repositories.CalendarJpaRepository;
import com.doodle.mini.infrastructure.out.persistence.repositories.UserJpaRepository;

@Component
public class UserAdapter implements UserRepository {

    private final UserJpaRepository userJpaRepository;
    private final CalendarJpaRepository calendarJpaRepository;
    private final UserMapperPersistence userMapperPersistence;

    public UserAdapter(
            UserJpaRepository userJpaRepository,
            CalendarJpaRepository calendarJpaRepository,
            UserMapperPersistence userMapperPersistence) {
        this.userJpaRepository = userJpaRepository;
        this.calendarJpaRepository = calendarJpaRepository;
        this.userMapperPersistence = userMapperPersistence;
    }

    @Override
    public Optional<User> findByEmail(@NonNull String email) {
        return userJpaRepository.findByEmail(email).map(userMapperPersistence::mapToUser);
    }

    @Override
    public boolean existUser(String email) {
        return userJpaRepository.existsByEmail(email);
    }

    @Override
    public User save(User user) {
        // map user to persistence entity
        UserEntity entity = userMapperPersistence.mapToUserEntity(user);

        // persisted user entity
        UserEntity persisted = userJpaRepository.save(entity);

        // create a calendar for him
        CalendarEntity calendarEntity = new CalendarEntity();
        calendarEntity.setId(UUID.randomUUID());
        calendarEntity.setUserId(persisted.getId());
        calendarJpaRepository.save(calendarEntity);

        // map entity to domain
        return userMapperPersistence.mapToUser(persisted);
    }

    @Override
    public Optional<User> findById(ID id) {
        return userJpaRepository.findById(id.getValue()).map(userMapperPersistence::mapToUser);
    }

    @Override
    public boolean existUser(ID id) {
        return userJpaRepository.existsById(id.getValue());
    }
}
