package com.example.service;

import com.example.model.User;

import java.util.List;
import java.util.Optional;

public interface IUserService {
    List<User> getAllUsers();
    Optional<User> getUserByEmail(String email);
    User upgradeToSubscriber(String email);
    User setRoleToUser(String email);
}
