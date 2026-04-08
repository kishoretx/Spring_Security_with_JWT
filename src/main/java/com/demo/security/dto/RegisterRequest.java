package com.demo.security.dto;

import jakarta.validation.constraints.*;

public record RegisterRequest(
    @NotBlank(message = "Username is required") String username,
    @NotBlank(message = "Password is required") @Size(min = 6) String password,
    @Email String email
) {}
