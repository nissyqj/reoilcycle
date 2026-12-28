package com.reoilcycle.model;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class WalletDao {

    public Wallet findWallet(int userId) throws SQLException {
        try (Connection con = Database.getConnection()) {
            return readWallet(con, userId, false);
        }
    }

    // Moves points into cash. Returns false if there are not enough points.
    public boolean convertPoints(int userId, int points, BigDecimal amount) throws SQLException {
        String updateUser = "UPDATE users SET point_balance = point_balance - ?, "
                + "cash_balance = cash_balance + ? WHERE id = ? AND point_balance >= ?";
        String addRecord = "INSERT INTO point_conversions (user_id, points, amount_rm) "
                + "VALUES (?, ?, ?)";

        try (Connection con = Database.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement user = con.prepareStatement(updateUser);
                 PreparedStatement record = con.prepareStatement(addRecord)) {
                user.setInt(1, points);
                user.setBigDecimal(2, amount);
                user.setInt(3, userId);
                user.setInt(4, points);
                if (user.executeUpdate() == 0) {
                    con.rollback();
                    return false;
                }

                record.setInt(1, userId);
                record.setInt(2, points);
                record.setBigDecimal(3, amount);
                record.executeUpdate();

                con.commit();
                return true;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // Saves a request. Returns false if the available cash is not enough.
    // The cash is only deducted when the admin approves the request.
    public boolean requestWithdrawal(int userId, BigDecimal amount) throws SQLException {
        String sql = "INSERT INTO withdrawals (user_id, amount_rm) VALUES (?, ?)";

        try (Connection con = Database.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                Wallet wallet = readWallet(con, userId, true);
                if (amount.compareTo(wallet.getAvailableCash()) > 0) {
                    con.rollback();
                    return false;
                }

                ps.setInt(1, userId);
                ps.setBigDecimal(2, amount);
                ps.executeUpdate();

                con.commit();
                return true;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    private Wallet readWallet(Connection con, int userId, boolean lock) throws SQLException {
        String userSql = "SELECT point_balance, cash_balance FROM users WHERE id = ?"
                + (lock ? " FOR UPDATE" : "");
        String pendingSql = "SELECT COALESCE(SUM(amount_rm), 0) AS pending FROM withdrawals "
                + "WHERE user_id = ? AND status = 'Pending Approval'";

        try (PreparedStatement user = con.prepareStatement(userSql);
             PreparedStatement pending = con.prepareStatement(pendingSql)) {
            user.setInt(1, userId);
            pending.setInt(1, userId);
            try (ResultSet userRow = user.executeQuery()) {
                if (!userRow.next()) {
                    throw new SQLException("User not found: " + userId);
                }
                int points = userRow.getInt("point_balance");
                BigDecimal cash = userRow.getBigDecimal("cash_balance");
                try (ResultSet pendingRow = pending.executeQuery()) {
                    pendingRow.next();
                    return new Wallet(points, cash, pendingRow.getBigDecimal("pending"));
                }
            }
        }
    }
}