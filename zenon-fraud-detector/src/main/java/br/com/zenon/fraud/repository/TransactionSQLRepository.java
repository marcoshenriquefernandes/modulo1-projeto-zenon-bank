package br.com.zenon.fraud.repository;

import br.com.zenon.fraud.model.Transaction;
import br.com.zenon.fraud.model.TransactionCustomer;
import br.com.zenon.fraud.model.TransactionType;
import br.com.zenon.fraud.util.SingleConnection;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class TransactionSQLRepository implements TransactionRepository {

    @Override
    public Optional<Transaction> findByOriginName(String originName) {
        String sql = "SELECT num_step, ind_type, vle_amount, nom_origin, old_balance_orig, new_balance_orig, nom_recipient, old_balance_recip, new_balance_recip, ind_fraud, ind_flagged_fraud\n" +
                       "FROM fraud_detector.TRANSACTIONS where nom_origin = ?";

        try (PreparedStatement ps = SingleConnection.connect().prepareStatement(sql)) {
            ps.setString(1, originName);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Integer step = rs.getInt("num_step");
                    String type = rs.getString("ind_type");
                    BigDecimal amount = rs.getBigDecimal("vle_amount");
                    String nomOrigin = rs.getString("nom_origin");
                    BigDecimal oldBalanceOrigin = rs.getBigDecimal("old_balance_orig");
                    BigDecimal newBalanceOrigin = rs.getBigDecimal("new_balance_orig");
                    String nomRecipient = rs.getString("nom_recipient");
                    BigDecimal oldBalanceRecipient = rs.getBigDecimal("old_balance_recip");
                    BigDecimal newBalanceRecipient = rs.getBigDecimal("new_balance_recip");
                    Boolean isFraud = rs.getInt("ind_fraud") == 1;
                    Boolean isFlaggedFraud = rs.getInt("ind_flagged_fraud") == 1;

                    TransactionCustomer origin =  new TransactionCustomer(nomOrigin, oldBalanceOrigin, newBalanceOrigin);
                    TransactionCustomer recipient = new TransactionCustomer(nomRecipient, oldBalanceRecipient, newBalanceRecipient);

                    return Optional.of(new Transaction(step, TransactionType.valueOf(type), amount, origin, recipient, isFraud, isFlaggedFraud));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return Optional.empty();
    }

    @Override
    public void save(Transaction transaction) {
        String sql = "INSERT INTO fraud_detector.TRANSACTIONS (num_step, ind_type, vle_amount, nom_origin, old_balance_orig, new_balance_orig, nom_recipient, old_balance_recip, new_balance_recip, ind_fraud, ind_flagged_fraud) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = SingleConnection.connect().prepareStatement(sql)) {
            ps.setInt(1, transaction.step());
            ps.setString(2, transaction.type().name());
            ps.setBigDecimal(3, transaction.amount());
            ps.setString(4, transaction.origin().name());
            ps.setBigDecimal(5, transaction.origin().newBalance());
            ps.setBigDecimal(6, transaction.origin().oldBalance());
            ps.setString(7, transaction.recipient().name());
            ps.setBigDecimal(8, transaction.recipient().newBalance());
            ps.setBigDecimal(9, transaction.recipient().oldBalance());
            ps.setInt(10, (transaction.isFraud() ? 1 : 0));
            ps.setInt(11, (transaction.isFlaggedFraud() ? 1 : 0));
            ps.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
