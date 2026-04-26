package br.com.zenon.fraud.repository;

import br.com.zenon.fraud.model.Transaction;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TransactionMapRepository implements TransactionRepository {

    private final Map<String, Transaction> transactions;

    public TransactionMapRepository() {
        transactions = Map.of();
    }

    public TransactionMapRepository(List<Transaction> transactions) {
        Objects.requireNonNull(transactions);
        this.transactions = transactions
                .stream()
                .collect(Collectors.toMap(t -> t.origin().name(), Function.identity()));
    }

    @Override
    public Optional<Transaction> findByOriginName(String originName) {
        for (Map.Entry<String, Transaction> entry : transactions.entrySet()) {
            if (entry.getKey().equals(originName)) {
                return Optional.of(entry.getValue());
            }
        }
        return Optional.empty();
    }

    @Override
    public void save(Transaction transaction) {
        transactions.put(transaction.origin().name(), transaction);
    }
}
