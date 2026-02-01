package com.doodle.mini.domain.port.out;

import com.doodle.mini.domain.entities.User;

import java.util.Optional;

public interface UserRepository {

    Optional<User> findByEmail(String email);

    boolean existUser(String email);

    User save(User user);
}
