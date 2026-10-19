package com.diplomatura.fintech.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateAccountRequest(
    @NotBlank(message = "El CBU es obligatorio")
    @Pattern(
            regexp = "\\d{22}",
            message = "El CBU debe contener exactamente 22 dígitos"
    )
    String cbu,

    @NotBlank(message = "El alias es obligatorio")
    @Size(
            max = 50,
            message = "El alias no puede superar los 50 caracteres"
    )
    String alias,

    @NotNull(message = "El userId es obligatorio")
    @Positive(message = "El userId debe ser mayor que cero")
    Long userId
) {
}
