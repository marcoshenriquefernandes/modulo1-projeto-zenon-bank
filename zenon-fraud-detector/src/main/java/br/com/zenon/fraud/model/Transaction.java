package br.com.zenon.fraud.model;

import java.math.BigDecimal;
import java.util.Objects;

public record Transaction(
        Integer step,
        TransactionType type,
        BigDecimal amount,
        TransactionCustomer origin,
        TransactionCustomer recipient,
        Boolean isFraud,
        Boolean isFlaggedFraud) {

    public Transaction {
        Objects.requireNonNull(step);
        Objects.requireNonNull(type);
        Objects.requireNonNull(amount);
        Objects.requireNonNull(origin);
        Objects.requireNonNull(recipient);

        if (step <= 0) {
            throw new IllegalArgumentException("step should be positive: " + step);
        }

        if (amount.signum() < 0) {
            throw new IllegalArgumentException("amount should be positive: " + amount);
        }
    }

    @Override
    public String toString() {
        return "Transaction[" + 
                "step=" + step +
                ", type=" + type + 
                ", amount=" + amount + 
                ", origin=" + origin + 
                ", recipient=" + recipient + 
                ", isFraud=" + isFraud + 
                ", isFlaggedFraud=" + isFlaggedFraud +
                ']';
    }


}



