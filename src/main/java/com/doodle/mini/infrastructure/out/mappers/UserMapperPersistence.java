package com.doodle.mini.infrastructure.out.mappers;

import org.springframework.stereotype.Component;

import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.infrastructure.out.persistence.entities.UserEntity;

@Component
public class UserMapperPersistence {

    public User mapToUser(UserEntity userEntity) {

        return User.builder()
                .id(ID.getId(userEntity.getId()))
                .email(userEntity.getEmail())
                .name(userEntity.getName())
                .lastname(userEntity.getLastname())
                .build();
    }

    public UserEntity mapToUserEntity(User user) {

        UserEntity userEntity = new UserEntity();
        userEntity.setId(user.getId().getValue());
        userEntity.setEmail(user.getEmail());
        userEntity.setName(user.getName());
        userEntity.setLastname(user.getLastname());
        return userEntity;
    }
}
