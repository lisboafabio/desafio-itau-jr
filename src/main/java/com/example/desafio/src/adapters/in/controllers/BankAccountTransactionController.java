package com.example.desafio.src.adapters.in.controllers;

import com.example.desafio.src.shared.dto.BankAccountTransactionDTO;
import com.example.desafio.src.shared.errors.InvalidArgumentRequestError;
import com.example.desafio.src.adapters.out.persistence.bankAccount.BankAccountTransactionRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
public class BankAccountTransactionController {

    private final BankAccountTransactionRepository repository;

    @Autowired
    public BankAccountTransactionController(BankAccountTransactionRepository repository) {
        this.repository = repository;
    }

    @Operation(
        description = "Persiste uma transação na base de dados",
        requestBody =  @io.swagger.v3.oas.annotations.parameters.RequestBody(
                required = true,
                content = @Content(
                    mediaType = "application/json",
                    schema =  @Schema(implementation = BankAccountTransactionDTO.class),
                    examples = {
                        @ExampleObject(
//                                        name = ""
                            value = "{ \"valor\": 123.45, \"dataHora\": \"2025-09-23T16:30:45.123Z\" }"
                        )
                    }
                )
        )
    )
    @ApiResponses(value = {
            @ApiResponse(
                    description = "No Content",
                    responseCode = "204"
            ),
            @ApiResponse(
                    description = "Unprocessable entity",
                    responseCode = "409",
                    content = @Content(
                            mediaType = "application/Json",
                            schema = @Schema(
                                    type = "object",
                                    example = "{ \"error\": \"A transação deve acontecer somente no passado\" }"
                            )
                    )
            ),
            @ApiResponse(
                    description = "Unprocessable entity",
                    responseCode = "409",
                    content = @Content(
                            mediaType = "application/Json",
                            schema = @Schema(
                                    type = "object",
                                    example = "{ \"error\": \"A transação não pode conter valor negativo\" }"
                            )
                    )
            ),
    }

    )
    @PostMapping("/transacao")
    public ResponseEntity<Object> store(@RequestBody BankAccountTransactionDTO transactionData) {
        if (transactionData.transactionOnFuture()) {
            return InvalidArgumentRequestError.returnResponse(
                    "A transação deve acontecer somente no passado",
                    HttpStatus.UNPROCESSABLE_ENTITY
            );
        }

        if (transactionData.negativeValue()) {
            return InvalidArgumentRequestError.returnResponse(
                    "A transação não pode conter valor negativo",
                    HttpStatus.UNPROCESSABLE_ENTITY
            );
        }

        repository.store(transactionData);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }

    @Operation(description = "Endpoint para deletar as transações")
    @ApiResponse(
        description = "OK",
        responseCode = "200",
        content = @Content()
    )
    @DeleteMapping("/transacao")
    public ResponseEntity<Object> delete() {
        repository.delete();
        return ResponseEntity.status(HttpStatus.OK).body(null);
    }

    @Operation(description = "Endpoint para trazer as estatisticas das transações no último minuto")
    @ApiResponse(
        description = "OK",
        responseCode = "200",
        content = @Content(
            mediaType = "application/Json",
            schema = @Schema(
                type = "object",
                example = "{ \"count\": \"10\", \"sum\": \"120\", \"avg\": \"133\", \"min\": \"10\", \"max\": \"22\"}"
            )
        )
    )
    @GetMapping("/estatistica")
    public ResponseEntity<Object> getStatistic() {
        return ResponseEntity.status(HttpStatus.OK).body(repository.getBankAccountStatistic());
    }
}
