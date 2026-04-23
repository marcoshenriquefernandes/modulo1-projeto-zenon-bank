package br.com.zenon.fraud;

import br.com.zenon.fraud.service.TransactionReport;

public class ReportMain {

    public static void main(String[] args) {
        TransactionReport report = new TransactionReport();
        TransactionReport.Statistics statistics = report.reportStatisticsTransactional("data/PS_20174392719_1491204439457_log.csv");
        System.out.println("Total de linhas: " + statistics.totalLines());
        System.out.println("Total de fraudes: " + statistics.totalFraud());
        System.out.println("Valor total transacionado: " + statistics.totalAmount());
    }
}
