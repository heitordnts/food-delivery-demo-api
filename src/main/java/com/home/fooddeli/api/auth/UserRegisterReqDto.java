package com.home.fooddeli.api.auth;

import jakarta.validation.constraints.*;

public record UserRegisterReqDto(
        @Email @NotNull
        String email,

        @NotNull @Size(min=3, max=32)
        String password,

        @NotNull
        @NotBlank
        String role) {
}
