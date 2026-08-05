package com.musalo.birthBackend.service;

import com.musalo.birthBackend.dto.ReviewRequest;
import com.musalo.birthBackend.dto.VerificationRequest;
import com.musalo.birthBackend.model.User;
import com.musalo.birthBackend.model.Verification;
import com.musalo.birthBackend.other.ValidStatus;
import com.musalo.birthBackend.repository.UserRepository;
import com.musalo.birthBackend.repository.VerificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VerificationService {
    private final VerificationRepository verificationRepository;
    private final UserRepository userRepository;

    public VerificationService(VerificationRepository verificationRepository, UserRepository userRepository) {
        this.verificationRepository = verificationRepository;
        this.userRepository = userRepository;
    }

    public Verification create(VerificationRequest request) {
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Verification verification = new Verification();
        verification.setUser(user);
        verification.setDescription(request.description());
        verification.setFilePath(request.filePath());
        verification.setMimeType(request.mimeType());
        verification.setUrl(request.url());
        verification.setStatus(ValidStatus.PENDING);
        return verificationRepository.save(verification);
    }

    public List<Verification> all() {
        return verificationRepository.findAllByOrderByIdDesc();
    }

    public List<Verification> byUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return verificationRepository.findByUserOrderByIdDesc(user);
    }

    public List<Verification> pending() {
        return verificationRepository.findByStatusOrderByIdDesc(ValidStatus.PENDING);
    }

    public Verification review(Long id, ReviewRequest request) {
        Verification verification = verificationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Verification request not found"));

        verification.setStatus(request.status());
        verification.setStaffDescription(request.staffDescription());
        return verificationRepository.save(verification);
    }
}
