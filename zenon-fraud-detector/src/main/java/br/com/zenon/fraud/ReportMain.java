package br.com.zenon.fraud;

import br.com.zenon.fraud.service.TransactionReport;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class ReportMain {

    public static void main(String[] args) {
        String language = args.length > 0 ? args[0] : "";
        ResourceBundle bundle;
        NumberFormat integerInstance;
        NumberFormat currencyInstance;

        if (language.equalsIgnoreCase("US")) {
            integerInstance = NumberFormat.getIntegerInstance(Locale.US);
            currencyInstance = DecimalFormat.getCurrencyInstance(Locale.US);
            bundle = ResourceBundle.getBundle("messages_us", Locale.US);
        } else {
            integerInstance = NumberFormat.getIntegerInstance();
            currencyInstance = DecimalFormat.getCurrencyInstance();
            bundle = ResourceBundle.getBundle("messages");
        }

        TransactionReport report = new TransactionReport();
        TransactionReport.Statistics statistics = report.reportStatisticsTransactional("data/PS_20174392719_1491204439457_log.csv");

        String totalLinesFormater = integerInstance.format(statistics.totalLines());
        String totalFraudFormater = integerInstance.format(statistics.totalFraud());
        String totalAmountFormater = currencyInstance.format(statistics.totalAmount());

        String totalLinesMessage = bundle.getString("transaction.report.totalLines");
        String totalFraudMessage = bundle.getString("transaction.report.totalFraud");
        String totalAmountMessage = bundle.getString("transaction.report.totalAmount");

        String msg = """
                %s: %s
                %s: %s
                %s: %s
                """.formatted(totalLinesMessage,
                              totalLinesFormater,
                              totalFraudMessage,
                              totalFraudFormater,
                              totalAmountMessage,
                              totalAmountFormater);

        System.out.println(msg);
    }
}



