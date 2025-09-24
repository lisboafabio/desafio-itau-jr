package com.example.desafio.src.adapters.in.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HealthCheckController {

    @Operation(description = "Endpoint para verificar se a aplicação está funcionanando")
    @ApiResponse(
        description = "OK",
        responseCode = "200",
        content = @Content(
        mediaType = "application/Json",
        schema = @Schema(
            type = "object",
            example = "{ \"status\": \"OK\", \"timestamp\": \"2025-09-23T16:30:45.123Z\" }"
        )
    ))
    @GetMapping("/health-check")
    public ResponseEntity<Object> getHealthCheck() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "OK");
        response.put("timestamp", OffsetDateTime.now().toString());

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
