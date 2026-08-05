package com.musalo.birthBackend.repository;

import com.musalo.birthBackend.model.User;
import com.musalo.birthBackend.model.Verification;
import com.musalo.birthBackend.other.ValidStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VerificationRepository extends JpaRepository<Verification, Long> {
    List<Verification> findByUserOrderByIdDesc(User user);

    List<Verification> findByStatusOrderByIdDesc(ValidStatus status);

    List<Verification> findAllByOrderByIdDesc();
}
