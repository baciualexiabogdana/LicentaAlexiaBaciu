package com.example.controller;

import com.example.model.User;
import com.example.service.IUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    private final IUserService userService;

    public UserController(IUserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<User> getAllUsers()
    {
        return this.userService.getAllUsers();
    }

    @PutMapping("/upgrade/{email}")
    public ResponseEntity<User> upgradeToSubscriber(@PathVariable String email) {
        User user = userService.upgradeToSubscriber(email);
        return ResponseEntity.ok(user);
    }
}
