package com.toptal.fooddeli.auth.controller;

public record UserRegisterReqDto(String email, String password, String role) {
}
