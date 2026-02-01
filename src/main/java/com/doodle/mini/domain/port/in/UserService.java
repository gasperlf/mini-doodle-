package com.doodle.mini.domain.port.in;

import com.doodle.mini.domain.commands.CreateUserCommand;
import com.doodle.mini.domain.entities.User;

public interface UserService {

    User createUser(CreateUserCommand createUserCommand);
}
