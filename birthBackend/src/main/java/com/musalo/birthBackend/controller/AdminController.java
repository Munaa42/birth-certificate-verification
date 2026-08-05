package com.musalo.birthBackend.controller;

import com.musalo.birthBackend.model.User;
import com.musalo.birthBackend.other.Role;
import com.musalo.birthBackend.repository.UserRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {
    private final UserRepository userRepository;

    public AdminController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/users")
    public List<User> users(@RequestParam(required = false) Role role) {
        if (role == null) {
            return userRepository.findAll();
        }
        return userRepository.findByRole(role);
    }
}
