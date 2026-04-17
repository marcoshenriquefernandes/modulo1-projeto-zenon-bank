package br.com.zenon.fraud.service.ingestion;

import br.com.zenon.fraud.model.Transaction;
import br.com.zenon.fraud.model.TransactionCustomer;
import br.com.zenon.fraud.model.TransactionType;

import java.io.BufferedReader;
import java.io.FileReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TransactionIngestor {

    public List<Transaction> readFile (String fileName) throws IllegalArgumentException {
        List<Optional<Transaction>> transactions = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line = br.readLine();
            int countLine = 0;

            while ((line = br.readLine()) != null) {
                if (countLine < 1000) {
                    transactions.add(parse(line));
                } else {
                    break;
                }
                countLine++;
            }
            return transactions.stream().flatMap(Optional::stream).toList();
        } catch (Exception e) {
            throw new RuntimeException("Error reading file: " +  fileName, e);
        }
    }

    private Optional<Transaction> parse(String line) {
        String[] values = line.split(",");

        try {
            int step = Integer.parseInt(values[0]);
            TransactionType type = TransactionType.valueOf(values[1]);
            BigDecimal amount = new BigDecimal(values[2]);
            TransactionCustomer origin = new TransactionCustomer(values[3], new BigDecimal(values[4]), new BigDecimal(values[5]));
            TransactionCustomer recipient = new TransactionCustomer(values[6], new BigDecimal(values[7]), new BigDecimal(values[8]));
            Boolean isFraud = values[9].equals("1");
            Boolean isFlaggedFraud = values[10].equals("1");

            return Optional.of(new Transaction(step, type, amount, origin, recipient, isFraud, isFlaggedFraud));
        } catch (Exception e) {
            System.out.println("Erro: " + line + " | " + e);
            return Optional.empty();
        }
    }

}
