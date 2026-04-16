package br.com.zenon.fraud;

import br.com.zenon.fraud.model.Transaction;
import br.com.zenon.fraud.service.ingestion.TransactionIngestor;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        TransactionIngestor ingestor = new TransactionIngestor();
        List<Transaction> transactions = ingestor.readFile("data/PS_20174392719_1491204439457_log.csv");
        System.out.println(transactions.size());

        transactions.stream().limit(10).forEach(System.out::println);
    }

}
