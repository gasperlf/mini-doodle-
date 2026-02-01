package com.doodle.mini.domain.port.out;

import java.util.Optional;

import com.doodle.mini.domain.entities.User;

public interface UserRepository {

    Optional<User> findByEmail(String email);

    boolean existUser(String email);

    User save(User user);
}
