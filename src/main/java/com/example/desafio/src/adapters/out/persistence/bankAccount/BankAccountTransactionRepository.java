package com.example.desafio.src.adapters.out.persistence.bankAccount;

import com.example.desafio.src.shared.dto.BankAccountTransactionDTO;
import com.example.desafio.src.domain.entities.BankAccountTransaction;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class BankAccountTransactionRepository implements IBankAccountTransactionRepository {

    private final Map<Long, BankAccountTransaction> fakeDatabase = new HashMap<>();
    private static final AtomicLong ID = new AtomicLong();

    public boolean store(BankAccountTransactionDTO transactionData) {
        BankAccountTransaction transaction = new BankAccountTransaction();
        transaction.setValue(transactionData.getValue());
        transaction.setTransactionDate(transactionData.getDate());

        fakeDatabase.put(ID.getAndIncrement(), transaction);
        return true;
    }

    public void delete() {
        fakeDatabase.clear();
    }

    public Map<Long, BankAccountTransaction> getAll() {
        return fakeDatabase;
    }
}
