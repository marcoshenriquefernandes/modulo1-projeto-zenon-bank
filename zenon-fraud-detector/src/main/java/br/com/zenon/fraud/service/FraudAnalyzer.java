package br.com.zenon.fraud.service;

import br.com.zenon.fraud.model.Transaction;
import br.com.zenon.fraud.model.TransactionType;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class FraudAnalyzer {

    public Long getFraudulentTransactionsCount(List<Transaction> list) {
        return list.stream()
                   .filter(Transaction::isFraud)
                   .count();
    }

    public List<BigDecimal> getHighValueFrauds(int limit, List<Transaction> list) {
        return list.stream()
                   .filter( t -> (t.isFraud() == true))
                   .sorted(Comparator.comparing(Transaction::amount).reversed())
                   .limit(limit)
                   .map(Transaction::amount)
                   .toList();
    }

    public List<String> getOriginCustomerNames(List<Transaction> list) {
        return list.stream()
                   .filter(Transaction::isFraud)
                   .sorted(Comparator.comparing(Transaction::amount).reversed())
                   .map(s -> (s.origin().name()))
                   .distinct()
                   .toList();
    }

    public BigDecimal getTotalFraudulentAmount(List<Transaction> list) {
        return list.stream()
                   .filter(Transaction::isFraud)
                   .map(Transaction::amount)
                   .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<TransactionType, Long> getFraudCountPerTransactionType(List<Transaction> list) {
        return list.stream()
                   .filter(Transaction::isFraud)
                   .collect(Collectors.groupingBy(Transaction::type, TreeMap::new, Collectors.counting()));
    }
}
