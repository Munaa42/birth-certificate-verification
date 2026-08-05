package com.musalo.birthBackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VerificationRequest(
        @NotNull Long userId,
        @NotBlank String description,
        String filePath,
        String mimeType,
        String url
) {
}
