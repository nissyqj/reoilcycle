package com.reoilcycle.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class WithdrawalDao {
    private static final String SELECT = "SELECT w.id, u.full_name, w.amount_rm, w.status, "
            + "w.requested_at FROM withdrawals w JOIN users u ON u.id = w.user_id ";

    // Returns the customer's requests, newest first
    public List<Withdrawal> findByUser(int userId) throws SQLException {
        String sql = SELECT + "WHERE w.user_id = ? ORDER BY w.id DESC";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            return readAll(ps);
        }
    }

    // Returns the requests waiting for the admin, oldest first
    public List<Withdrawal> findPending() throws SQLException {
        String sql = SELECT + "WHERE w.status = 'Pending Approval' ORDER BY w.id";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            return readAll(ps);
        }
    }

    // Approves the request and deducts the cash together.
    // Returns false if it was already processed or the balance is not enough.
    public boolean approve(int withdrawalId) throws SQLException {
        String deductCash = "UPDATE users u JOIN withdrawals w ON w.user_id = u.id "
                + "SET u.cash_balance = u.cash_balance - w.amount_rm "
                + "WHERE w.id = ? AND u.cash_balance >= w.amount_rm";

        try (Connection con = Database.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement cash = con.prepareStatement(deductCash)) {
                if (!changeStatus(con, withdrawalId, "Approved")) {
                    con.rollback();
                    return false;
                }

                cash.setInt(1, withdrawalId);
                if (cash.executeUpdate() == 0) {
                    con.rollback();
                    return false;
                }

                con.commit();
                return true;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // Rejects the request. The customer's cash does not change.
    public boolean reject(int withdrawalId) throws SQLException {
        try (Connection con = Database.getConnection()) {
            return changeStatus(con, withdrawalId, "Rejected");
        }
    }

    private boolean changeStatus(Connection con, int withdrawalId, String status)
            throws SQLException {
        String sql = "UPDATE withdrawals SET status = ? "
                + "WHERE id = ? AND status = 'Pending Approval'";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, withdrawalId);
            return ps.executeUpdate() == 1;
        }
    }

    private List<Withdrawal> readAll(PreparedStatement ps) throws SQLException {
        List<Withdrawal> withdrawals = new ArrayList<>();
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                withdrawals.add(new Withdrawal(
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getBigDecimal("amount_rm"),
                        rs.getString("status"),
                        rs.getTimestamp("requested_at").toLocalDateTime()));
            }
        }
        return withdrawals;
    }
}