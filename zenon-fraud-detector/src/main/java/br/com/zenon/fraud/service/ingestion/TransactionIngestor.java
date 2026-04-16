package br.com.zenon.fraud.service.ingestion;

import br.com.zenon.fraud.model.Transaction;
import br.com.zenon.fraud.model.TransactionCustomer;
import br.com.zenon.fraud.model.TransactionType;

import java.io.BufferedReader;
import java.io.FileReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class TransactionIngestor {

    public List<Transaction> readFile (String fileName) {
        List<Transaction> transactions = new ArrayList<>();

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
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return transactions;
    }

    private Transaction parse(String line) {
        String[] values = line.split(",");

        return new Transaction(
                Integer.parseInt(values[0]),
                TransactionType.valueOf(values[1]),
                new BigDecimal(values[2]),
                new TransactionCustomer(values[3], new BigDecimal(values[4]), new BigDecimal(values[5])),
                new TransactionCustomer(values[6], new BigDecimal(values[7]), new BigDecimal(values[8])),
                values[9].equals("1"),
                values[10].equals("1")
                );

    }

}
