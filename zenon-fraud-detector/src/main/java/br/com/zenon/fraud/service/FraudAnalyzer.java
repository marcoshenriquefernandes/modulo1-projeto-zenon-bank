package br.com.zenon.fraud.service;

import br.com.zenon.fraud.model.Transaction;
import br.com.zenon.fraud.model.TransactionType;

import java.math.BigDecimal;

import java.util.*;
import java.util.stream.Collectors;

public class FraudAnalyzer {
    private final List<Transaction> transactions;

    public FraudAnalyzer(List<Transaction> transactions) {
        Objects.requireNonNull(transactions);
        this.transactions = transactions;
    }

    public Long getFraudulentTransactionsCount() {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .count();
    }

    public List<BigDecimal> getHighValueFrauds(int limit) {
        return transactions.stream()
                .filter( t -> (t.isFraud() == true))
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .limit(limit)
                .map(Transaction::amount)
                .toList();
    }

    public List<String> getOriginCustomerNames(int limit) {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .map(s -> (s.origin().name()))
                .distinct()
                .limit(limit)
                .toList();
    }

    public BigDecimal getTotalFraudulentAmount() {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<TransactionType, Long> getFraudCountPerTransactionType() {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .collect(Collectors.groupingBy(Transaction::type, TreeMap::new, Collectors.counting()));
    }
}
