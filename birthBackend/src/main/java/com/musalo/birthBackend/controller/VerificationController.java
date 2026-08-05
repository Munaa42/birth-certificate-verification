package com.musalo.birthBackend.controller;

import com.musalo.birthBackend.dto.ReviewRequest;
import com.musalo.birthBackend.dto.VerificationRequest;
import com.musalo.birthBackend.model.Verification;
import com.musalo.birthBackend.service.VerificationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/verifications")
@CrossOrigin(origins = "*")
public class VerificationController {
    private final VerificationService verificationService;

    public VerificationController(VerificationService verificationService) {
        this.verificationService = verificationService;
    }

    @PostMapping
    public Verification create(@Valid @RequestBody VerificationRequest request) {
        return verificationService.create(request);
    }

    @GetMapping
    public List<Verification> all() {
        return verificationService.all();
    }

    @GetMapping("/user/{userId}")
    public List<Verification> byUser(@PathVariable Long userId) {
        return verificationService.byUser(userId);
    }

    @GetMapping("/pending")
    public List<Verification> pending() {
        return verificationService.pending();
    }

    @PutMapping("/{id}/review")
    public Verification review(@PathVariable Long id, @Valid @RequestBody ReviewRequest request) {
        return verificationService.review(id, request);
    }
}
