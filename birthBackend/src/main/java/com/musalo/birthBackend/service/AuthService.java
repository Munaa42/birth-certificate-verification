package com.musalo.birthBackend.service;

import com.musalo.birthBackend.dto.LoginRequest;
import com.musalo.birthBackend.dto.RegisterRequest;
import com.musalo.birthBackend.model.User;
import com.musalo.birthBackend.other.Role;
import com.musalo.birthBackend.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already exists");
        }
        if (userRepository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username already exists");
        }
        if (userRepository.existsByZanId(request.zanId())) {
            throw new IllegalArgumentException("ZAN ID already exists");
        }

        User user = new User();
        user.setFullName(request.fullName());
        user.setEmail(request.email());
        user.setUsername(request.username());
        user.setZanId(request.zanId());
        user.setRole(request.role() == null ? Role.USER : request.role());
        user.setGender(request.gender());
        user.setPassword(request.password());
        user.setAddress(request.address());
        return userRepository.save(user);
    }

    public User login(LoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        if (!user.getPassword().equals(request.password())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        return user;
    }
}
