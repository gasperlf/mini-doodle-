package com.doodle.mini.application.services;

import org.springframework.stereotype.Service;

import com.doodle.mini.domain.commands.CreateUserCommand;
import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.exceptions.FoundResourceException;
import com.doodle.mini.domain.port.in.UserService;
import com.doodle.mini.domain.port.out.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(CreateUserCommand createUserCommand) {

        // check if user is already registered in the system
        if (userRepository.existUser(createUserCommand.email())) {
            throw new FoundResourceException("User already exist in the system");
        }

        // create instance of user
        User user = createUserCommand.createUser();

        // registered user
        User persistedUser = userRepository.save(user);

        log.info("User created with id= {}", user.getId());

        return persistedUser;
    }
}
