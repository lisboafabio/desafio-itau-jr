package com.example.desafio.src.shared.errors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;

public class InvalidArgumentRequestError {
    public static ResponseEntity<Object> returnResponse(String message, HttpStatus status) {
        HashMap<String, String> response = new HashMap<>();
        response.put("error", message);
        return ResponseEntity.status(status).body(response);
    }
}
