package br.com.zenon.fraud;

import br.com.zenon.fraud.model.Transaction;
import br.com.zenon.fraud.repository.TransactionRepository;
import br.com.zenon.fraud.repository.TransactionSQLRepository;
import br.com.zenon.fraud.service.TransactionIngestor;

import java.util.List;

public class DBMain {

    public static void main(String[] args) {
        TransactionIngestor ingestor = new TransactionIngestor();
        List<Transaction> transactions = ingestor.readFile("data/PS_20174392719_1491204439457_log.csv");

        TransactionRepository repository = new TransactionSQLRepository();

        for (Transaction t : transactions) {
            repository.save(t);
        }

        String originNamePresent = "C1231006815";
        String originNameNotPresent = "C12345";

        System.out.println();
        repository.findByOriginName(originNamePresent)
                .ifPresentOrElse(System.out::println, () -> System.out.println("Transaction Not found: " + originNamePresent)
        );

        System.out.println();
        repository.findByOriginName(originNameNotPresent)
                .ifPresentOrElse(System.out::println, () -> System.out.println("Transaction Not found: " + originNameNotPresent)
        );

    }
}
