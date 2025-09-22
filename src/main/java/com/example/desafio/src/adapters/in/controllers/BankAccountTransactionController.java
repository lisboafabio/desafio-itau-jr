package com.example.desafio.src.adapters.in.controllers;

import com.example.desafio.src.shared.dto.BankAccountTransactionDTO;
import com.example.desafio.src.shared.errors.InvalidArgumentRequestError;
import com.example.desafio.src.adapters.out.persistence.bankAccount.BankAccountTransactionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankAccountTransactionController {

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

        BankAccountTransactionRepository transaction = new BankAccountTransactionRepository();
        transaction.store(transactionData);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }

    @DeleteMapping("/transacao")
    public ResponseEntity<Object> delete() {
        BankAccountTransactionRepository transaction = new BankAccountTransactionRepository();
        transaction.delete();
        return ResponseEntity.status(HttpStatus.OK).body(null);
    }

}
