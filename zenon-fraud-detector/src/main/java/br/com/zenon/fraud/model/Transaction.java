package br.com.zenon.fraud.model;

import java.math.BigDecimal;

public record Transaction(
        Integer step,
        TransactionType type,
        BigDecimal amount,
        TransactionCustomer origin,
        TransactionCustomer recipient,
        Boolean isFraud,
        Boolean isFlaggedFraud) {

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



