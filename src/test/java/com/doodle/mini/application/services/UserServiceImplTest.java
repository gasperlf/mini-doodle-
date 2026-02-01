package com.doodle.mini.application.services;

import com.doodle.mini.domain.commands.CreateUserCommand;
import com.doodle.mini.domain.entities.User;
import com.doodle.mini.domain.exceptions.FoundResourceException;
import com.doodle.mini.domain.port.out.UserRepository;
import com.doodle.mini.domain.vo.ID;
import com.doodle.mini.infrastructure.out.persistence.entities.UserEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @InjectMocks
    UserServiceImpl sut;

    @Mock
    UserRepository userRepository;

    @Captor
    ArgumentCaptor<String> argumentCaptor;


    @Test
    void createUser() {

        //arrange
        CreateUserCommand createUserCommand = new CreateUserCommand("lewisfr@server.com", "Lewis", "Florez");
        when(userRepository.existUser(anyString())).thenReturn(false);
        when(userRepository.save(any(User.class))).thenReturn(User.builder()
                        .id(ID.getId(UUID.randomUUID()))
                        .name(createUserCommand.name())
                        .email(createUserCommand.email())
                        .lastname(createUserCommand.lastname())
                        .build()
                );

        User user = sut.createUser(createUserCommand);
        Assertions.assertNotNull(user);
        Assertions.assertNotNull(user.getId());
        Assertions.assertNotNull(user.getEmail());
        Assertions.assertNotNull(user.getName());
        Assertions.assertNotNull(user.getLastname());

        Mockito.verify(userRepository, times(1)).existUser(argumentCaptor.capture());
        Assertions.assertEquals(argumentCaptor.getValue(), user.getEmail());

    }

    @Test
    void createUserAlreadyExists() {

        //arrange
        CreateUserCommand createUserCommand = new CreateUserCommand("lewisfr@server.com", "Lewis", "Florez");
        when(userRepository.existUser(anyString())).thenReturn(true);


        FoundResourceException exception = assertThrows(FoundResourceException.class,()->  sut.createUser(createUserCommand));

        Assertions.assertNotNull(exception);
        Assertions.assertNotNull(exception.getMessage());
        Mockito.verify(userRepository, times(1)).existUser(argumentCaptor.capture());
        Assertions.assertEquals(argumentCaptor.getValue(), createUserCommand.email());

    }
}