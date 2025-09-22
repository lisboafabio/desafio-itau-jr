package com.example.desafio.src.shared.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;

public class BankAccountTransactionDTO {

    @JsonProperty("valor")
    private double value;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
    @JsonProperty("dataHora")
    private OffsetDateTime date;

    public void setValue(double value) {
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
