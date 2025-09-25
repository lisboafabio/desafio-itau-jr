package com.example.desafio.src.shared.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;

import java.time.OffsetDateTime;

public class BankAccountTransactionDTO {

    @NotNull(message = "valor não pode ser null")
    @PositiveOrZero(message = "O valor não pode ser negativo")
    @JsonProperty("valor")
    private Double value;

    @NotNull(message = "dataHora não pode ser null")
    @PastOrPresent(message = "A data tem de ser somente no passado. Podendo ter ocorrida há segundos")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
    @JsonProperty("dataHora")
    private OffsetDateTime date;

    public void setValue(Double value) {
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    public void setDate(OffsetDateTime date) {
        this.date = date;
    }

    public OffsetDateTime getDate() {
        return date;
    }

    public boolean negativeValue() {
        return value < 0;
    }

    public boolean transactionOnFuture() {
        return date.isAfter(OffsetDateTime.now());
    }
}
