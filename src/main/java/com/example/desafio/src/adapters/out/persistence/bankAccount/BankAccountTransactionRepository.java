package com.example.desafio.src.adapters.out.persistence.bankAccount;

import com.example.desafio.src.shared.dto.BankAccountTransactionDTO;
import com.example.desafio.src.domain.entities.BankAccountTransaction;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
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

    public Map<String, Number> getBankAccountStatistic() {
        Map<String, Number> statisctMap = new HashMap<>();

        if (fakeDatabase.isEmpty()) {
            statisctMap.put("count", 0);
            statisctMap.put("sum", 0);
            statisctMap.put("avg", 0);
            statisctMap.put("min", 0);
            statisctMap.put("max", 0);

            return statisctMap;
        }

        Map<Long, BankAccountTransaction> statisticData = fakeDatabase.entrySet()
                .stream()
                .filter(entry -> {
                    OffsetDateTime transactionDate = entry.getValue().getTransactionDate();
                    OffsetDateTime now =  OffsetDateTime.now();

                    return (transactionDate.isBefore(now) && transactionDate.isAfter(now.minusMinutes(1)));
                })
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        int count = statisticData.size();

        if (count == 0) {
            statisctMap.put("count", 0);
            statisctMap.put("sum", 0);
            statisctMap.put("avg", 0);
            statisctMap.put("min", 0);
            statisctMap.put("max", 0);
            return statisctMap;
        }

        double sum = this.getAmountOfBankAccountTransactions(statisticData);
        statisctMap.put("count", count);
        statisctMap.put("sum", sum);
        statisctMap.put("avg", sum / count);
        statisctMap.put("min", this.getMinBankAccountTransactionValue(statisticData));
        statisctMap.put("max", this.getMaxBankAccountTransactionValue(statisticData));

        return statisctMap;
    }

    private double getAmountOfBankAccountTransactions(Map<Long, BankAccountTransaction> bankAccountTransactions)
    {
        double amount = 0;

        for (BankAccountTransaction bankAccountTransaction : bankAccountTransactions.values()) {
            amount += bankAccountTransaction.getValue();
        }

        return amount;
    }

    private double getMinBankAccountTransactionValue(Map<Long, BankAccountTransaction> bankAccountTransactions)
    {
        double min = Double.MAX_VALUE;
        for (BankAccountTransaction bankAccountTransaction : bankAccountTransactions.values()) {
            if (bankAccountTransaction.getValue() < min) {
                min = bankAccountTransaction.getValue();
            }
        }

        return min;
    }

    private double getMaxBankAccountTransactionValue(Map<Long, BankAccountTransaction> bankAccountTransactions)
    {
        double max = Double.MIN_VALUE;
        for (BankAccountTransaction bankAccountTransaction : bankAccountTransactions.values()) {
            if (bankAccountTransaction.getValue() > max) {
                max = bankAccountTransaction.getValue();
            }
        }

        return max;
    }

}
