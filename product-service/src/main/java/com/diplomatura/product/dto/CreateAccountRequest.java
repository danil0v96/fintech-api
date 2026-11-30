package com.diplomatura.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateAccountRequest(
        @NotBlank @Pattern(regexp = "\\d{22}") String cbu,
        @NotBlank @Size(max = 50) String alias,
        @NotNull @Positive Long customerId) {
}
