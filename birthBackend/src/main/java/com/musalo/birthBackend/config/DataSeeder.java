package com.musalo.birthBackend.config;

import com.musalo.birthBackend.model.User;
import com.musalo.birthBackend.other.Gender;
import com.musalo.birthBackend.other.Role;
import com.musalo.birthBackend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {
    private final UserRepository userRepository;

    public DataSeeder(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) {
        createUserIfMissing("admin@birth.local", "admin", "ADMIN-001", "System Admin", Role.ADMIN);
        createUserIfMissing("staff@birth.local", "staff", "STAFF-001", "Verification Staff", Role.STAFF);
    }

    private void createUserIfMissing(String email, String username, String zanId, String fullName, Role role) {
        if (userRepository.existsByEmail(email)) {
            return;
        }

        User user = new User();
        user.setEmail(email);
        user.setUsername(username);
        user.setZanId(zanId);
        user.setFullName(fullName);
        user.setRole(role);
        user.setGender(Gender.male);
        user.setPassword("123456");
        user.setAddress("Birth Verification Office");
        userRepository.save(user);
    }
}
