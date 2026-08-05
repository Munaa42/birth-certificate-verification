package com.musalo.birthBackend.dto;

import com.musalo.birthBackend.other.Gender;
import com.musalo.birthBackend.other.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(
        @NotBlank String fullName,
        @Email @NotBlank String email,
        @NotBlank String username,
        @NotBlank String zanId,
        Role role,
        Gender gender,
        @NotBlank String password,
        String address
) {
}
