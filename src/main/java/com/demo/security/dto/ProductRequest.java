package com.demo.security.dto;

import jakarta.validation.constraints.*;

public record ProductRequest(
    @NotBlank String name,
    String description,
    @NotNull @Positive Double price,
    @NotNull @PositiveOrZero Integer quantity
) {}
