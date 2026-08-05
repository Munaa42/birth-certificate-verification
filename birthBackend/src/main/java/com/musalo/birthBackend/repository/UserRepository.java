package com.musalo.birthBackend.repository;

import com.musalo.birthBackend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsByZanId(String zanId);

    List<User> findByRole(com.musalo.birthBackend.other.Role role);
}
