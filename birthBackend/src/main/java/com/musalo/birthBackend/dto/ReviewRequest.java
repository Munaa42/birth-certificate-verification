package com.musalo.birthBackend.dto;

import com.musalo.birthBackend.other.ValidStatus;
import jakarta.validation.constraints.NotNull;

public record ReviewRequest(
        @NotNull ValidStatus status,
        String staffDescription
) {
}
