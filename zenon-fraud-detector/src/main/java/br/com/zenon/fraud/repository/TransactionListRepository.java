package br.com.zenon.fraud.repository;

import br.com.zenon.fraud.model.Transaction;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class TransactionListRepository implements TransactionRepository {

    private final List<Transaction> transactions;

    public TransactionListRepository() {
        transactions = List.of();
    }

    public TransactionListRepository(List<Transaction> transactions) {
        Objects.requireNonNull(transactions);
        this.transactions = transactions;
    }

    @Override
    public Optional<Transaction> findByOriginName(String originName) {
        for (Transaction t : this.transactions) {
            if (t.origin().name().equals(originName)) {
                return Optional.of(t);
            }
        }
        return Optional.empty();
    }

    @Override
    public void save(Transaction transaction) {
        transactions.add(transaction);
    }
}
