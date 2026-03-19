package com.strategy.cargo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CalculateException.class)
    @ResponseStatus(HttpStatus.CONFLICT)  // 409
    public ResponseEntity<String> handleCalculateException(CalculateException ex) {
        return new ResponseEntity<>(
                ex.getMessage(),
                HttpStatus.CONFLICT
        );
    }

    @ExceptionHandler(PricingException.class)
    @ResponseStatus(HttpStatus.CONFLICT)  // 409
    public ResponseEntity<String> handlePricingException(PricingException ex) {
        return new ResponseEntity<>(
                ex.getMessage(),
                HttpStatus.CONFLICT
        );
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)  // 500
    public ResponseEntity<String> handleGlobalException(Exception ex) {
        return new ResponseEntity<>(
                "Bir hata oluştu: " + ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}