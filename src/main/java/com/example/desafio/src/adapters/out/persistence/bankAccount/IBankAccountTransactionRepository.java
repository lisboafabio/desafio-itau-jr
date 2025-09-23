package com.example.desafio.src.adapters.out.persistence.bankAccount;

import com.example.desafio.src.shared.dto.BankAccountTransactionDTO;

import java.util.Map;

public interface IBankAccountTransactionRepository {
    public boolean store(BankAccountTransactionDTO transactionData);
    public void delete();
    public Map<String, Number> getBankAccountStatistic();

}
