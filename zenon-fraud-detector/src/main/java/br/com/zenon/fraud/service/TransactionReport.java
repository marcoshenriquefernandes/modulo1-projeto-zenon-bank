package br.com.zenon.fraud.service;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;
import java.util.stream.Stream;

public class TransactionReport {

    public record Statistics (long totalLines, long totalFraud, BigDecimal totalAmount){
    }

    public Statistics reportStatisticsTransactional (String fileName) throws IllegalArgumentException {
        Path path = Paths.get(fileName);

        try (Stream<String> lines = Files.lines(path)) {
            return lines
                    .skip(1)
                    .flatMap(line -> parseReport(line).stream())
                    .reduce(new Statistics(0, 0, BigDecimal.ZERO), (s1, s2) -> new Statistics(
                            s1.totalLines() + s2.totalLines(),
                            s1.totalFraud() + s2.totalFraud(),
                            s1.totalAmount().add(s2.totalAmount())
                    ));
        } catch (Exception e) {
            throw new RuntimeException("Error reading file: " +  fileName, e);
        }
    }

    private Optional<Statistics> parseReport(String line) {
        String[] values = line.split(",");

        try {
            if (values[2] == null || values[2].trim().isEmpty()) {
                throw new IllegalArgumentException("The value of amount cannot be null or empty.");
            }
            BigDecimal amount = new BigDecimal(values[2]);
            long isFraud = "1".equals(values[9]) ? 1 : 0;

            return Optional.of(new Statistics(1, isFraud, amount));
        } catch (Exception e) {
            System.out.println("Erro: " + line + " | " + e);
            return Optional.empty();
        }
    }
}
