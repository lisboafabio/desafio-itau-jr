package com.example.desafio.src.domain.entities;

import java.time.OffsetDateTime;

public class BankAccountTransaction {

    private double value;
    private OffsetDateTime transactionDate;

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public void setTransactionDate(OffsetDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public OffsetDateTime getTransactionDate() {
        return transactionDate;
    }

}
