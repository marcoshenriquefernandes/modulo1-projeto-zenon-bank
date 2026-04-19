package br.com.zenon.fraud;

import br.com.zenon.fraud.model.Transaction;
import br.com.zenon.fraud.model.TransactionCustomer;
import br.com.zenon.fraud.model.TransactionType;
import br.com.zenon.fraud.service.FraudAnalyzer;
import br.com.zenon.fraud.service.TransactionIngestor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        System.out.println("\n---------------------------------------------------------------------------------------\n");
        Transaction t1 = new Transaction(
                1,
                TransactionType.PAYMENT,
                BigDecimal.valueOf(9839.64),
                new TransactionCustomer("C1231006815", BigDecimal.valueOf(170136.0), BigDecimal.valueOf(160296.36)),
                new TransactionCustomer("M1979787155", BigDecimal.valueOf(0.0), BigDecimal.valueOf(0.0)),
                false,
                false);

        Transaction t2 = new Transaction(
                2,
                TransactionType.CASH_OUT,
                BigDecimal.valueOf(850002.52),
                new TransactionCustomer("C1280323807", BigDecimal.valueOf(850002.52), BigDecimal.valueOf(0.0)),
                new TransactionCustomer("C873221189", BigDecimal.valueOf(6510099.11), BigDecimal.valueOf(7360101.63)),
                true,
                false);

        System.out.println(t1);
        System.out.println(t2);

        System.out.println("\n---------------------------------------------------------------------------------------\n");
        TransactionIngestor ingestor = new TransactionIngestor();
        List<Transaction> transactions = ingestor.readFile("data/PS_20174392719_1491204439457_log.csv");
        System.out.println(transactions.size());
        transactions.stream().limit(10).forEach(System.out::println);

        System.out.println("\n---------------------------------------------------------------------------------------\n");
        List<Transaction> transactionsBad = ingestor.readFile("data/paysim_with_bad_data.csv");
        System.out.println(transactionsBad.size());
        transactionsBad.stream().limit(10).forEach(System.out::println);

        System.out.println("\n---------------------------------------------------------------------------------------\n");
        FraudAnalyzer analyzer = new FraudAnalyzer();
        System.out.println("1. Total de Fraudes: " + analyzer.getFraudulentTransactionsCount(transactions) + "\n");
        System.out.println("2. Top 3 Fraudes de Maior Valor: ");

        List<BigDecimal> listHighFrauds = analyzer.getHighValueFrauds(3, transactions);
        listHighFrauds.forEach(f -> System.out.println(f.toPlainString()));

        System.out.println("\n3. Clientes Suspeitos: ");
        List<String> namesOrig = analyzer.getOriginCustomerNames(transactions);
        namesOrig.stream().limit(5).forEach(System.out::println);

        System.out.println("\n4. Prejuízo Total: " + analyzer.getTotalFraudulentAmount(transactions).toPlainString());

        System.out.println("\n5. Fraudes por Tipo: ");
        Map<TransactionType, Long> fraudCountPerTransactionType = analyzer.getFraudCountPerTransactionType(transactions);
        fraudCountPerTransactionType.forEach((tipo, quantity) -> System.out.println(" - " + tipo + ": " + quantity));

        System.out.println("\n---------------------------------------------------------------------------------------\n");
    }

}
