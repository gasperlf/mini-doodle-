package com.doodle.mini.domain.port.out;

import java.util.Optional;

import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.vo.ID;

public interface UserRepository {

    Optional<User> findById(ID id);

    Optional<User> findByEmail(String email);

    boolean existUser(String email);

    boolean existUser(ID id);

    User save(User user);
}
