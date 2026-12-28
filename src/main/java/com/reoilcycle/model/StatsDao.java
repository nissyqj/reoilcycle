package com.reoilcycle.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

public class StatsDao {

    public Map<String, String> getCustomerStats(int userId) throws SQLException {
        String sql = "SELECT u.point_balance, u.cash_balance, "
                + "(SELECT s.status FROM oil_submissions s WHERE s.user_id = u.id "
                + "ORDER BY s.id DESC LIMIT 1) AS latest_status "
                + "FROM users u WHERE u.id = ?";
        Map<String, String> stats = new LinkedHashMap<>();
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String status = rs.getString("latest_status");
                    stats.put("Reward points", rs.getString("point_balance"));
                    stats.put("Cash balance", "RM " + rs.getString("cash_balance"));
                    stats.put("Latest submission", status == null ? "No submission yet" : status);
                }
            }
        }
        return stats;
    }

    public Map<String, String> getAdminStats() throws SQLException {
        String sql = "SELECT "
                + "(SELECT COUNT(*) FROM users WHERE role = 'CUSTOMER') AS customers, "
                + "(SELECT COUNT(*) FROM oil_submissions "
                + "WHERE status = 'Pending Verification') AS pending, "
                + "(SELECT COALESCE(SUM(verified_kg), 0) FROM oil_submissions) AS total_kg, "
                + "(SELECT COALESCE(SUM(points_earned), 0) FROM oil_submissions) AS total_points";
        Map<String, String> stats = new LinkedHashMap<>();
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                stats.put("Customers", rs.getString("customers"));
                stats.put("Pending submissions", rs.getString("pending"));
                stats.put("Total recycled oil", rs.getString("total_kg") + " kg");
                stats.put("Reward points distributed", rs.getString("total_points"));
            }
        }
        return stats;
    }
}