package com.toptal.fooddeli.api.exception;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleIllegalArgument(Exception ex, HttpServletRequest request) {
        return ResponseEntity.badRequest().body("ERRO DO KRL");
    }
}
