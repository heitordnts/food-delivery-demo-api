package com.toptal.fooddeli.api.auth;

public record UserRegisterReqDto(String email, String password, String role) {
}
