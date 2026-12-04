package com.example.demo.exception;

import org.springframework.http.HttpStatus;

public class ResponseStatusException extends RuntimeException {
    public ResponseStatusException(HttpStatus forbidden, String message) {
        super(message);
    }
}
