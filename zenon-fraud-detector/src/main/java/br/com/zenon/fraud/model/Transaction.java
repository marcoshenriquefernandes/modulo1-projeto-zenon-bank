package br.com.zenon.fraud.model;

import java.math.BigDecimal;

public record Transaction(
        Integer step,
        TransactionType type,
        BigDecimal amount,
        TransactionCustomer source,
        TransactionCustomer destination,
        Boolean isFraud,
        Boolean isFlaggedFraud) {

    @Override
    public String toString() {
        return "Transaction{" + "\n" +
                "- step=" + step + "\n" +
                "- type=" + type + "\n" +
                "- amount=" + amount + "\n" +
                "- source=" + source + "\n" +
                "- destination=" + destination + "\n" +
                "- isFraud=" + isFraud + "\n" +
                "- isFlaggedFraud=" + isFlaggedFraud +
                '}';
    }
}



