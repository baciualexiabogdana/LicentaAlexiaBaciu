package com.example.service;

import com.example.model.Role;
import com.example.model.User;
import com.example.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void getAllUsers_shouldReturnList() {
        List<User> users = List.of(new User(), new User());

        when(userRepository.findAll()).thenReturn(users);

        List<User> result = userService.getAllUsers();

        assertEquals(2, result.size());
        verify(userRepository).findAll();
    }

    @Test
    void getUserByEmail_shouldReturnUser() {
        User user = new User();
        user.setEmail("test@test.com");

        when(userRepository.findByEmail("test@test.com"))
                .thenReturn(Optional.of(user));

        Optional<User> result = userService.getUserByEmail("test@test.com");

        assertTrue(result.isPresent());
        assertEquals("test@test.com", result.get().getUsername());
    }

    @Test
    void getUserByEmail_shouldReturnEmpty_whenNotFound() {
        when(userRepository.findByEmail("test@test.com"))
                .thenReturn(Optional.empty());

        Optional<User> result = userService.getUserByEmail("test@test.com");

        assertTrue(result.isEmpty());
    }

    @Test
    void upgradeToSubscriber_shouldSetRoleToSubscriber() {
        User user = new User();
        user.setEmail("test@test.com");
        user.setRole(Role.USER);

        when(userRepository.findByEmail("test@test.com"))
                .thenReturn(Optional.of(user));

        when(userRepository.save(user)).thenReturn(user);

        User result = userService.upgradeToSubscriber("test@test.com");

        assertEquals(Role.SUBSCRIBER, result.getRole());
        verify(userRepository).save(user);
    }

    @Test
    void upgradeToSubscriber_shouldThrow_whenUserNotFound() {
        when(userRepository.findByEmail("test@test.com"))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> userService.upgradeToSubscriber("test@test.com"));
    }

    @Test
    void setRoleToUser_shouldSetRoleToUser() {
        User user = new User();
        user.setEmail("test@test.com");
        user.setRole(Role.SUBSCRIBER);

        when(userRepository.findByEmail("test@test.com"))
                .thenReturn(Optional.of(user));

        when(userRepository.save(user)).thenReturn(user);

        User result = userService.setRoleToUser("test@test.com");

        assertEquals(Role.USER, result.getRole());
        verify(userRepository).save(user);
    }

    @Test
    void setRoleToUser_shouldThrow_whenUserNotFound() {
        when(userRepository.findByEmail("test@test.com"))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> userService.setRoleToUser("test@test.com"));
    }
}
