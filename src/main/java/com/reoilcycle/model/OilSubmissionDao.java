package com.reoilcycle.model;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OilSubmissionDao {

    // The status is set to "Pending Verification" by the database
    public void create(int userId, BigDecimal kg) throws SQLException {
        String sql = "INSERT INTO oil_submissions (user_id, submitted_kg) VALUES (?, ?)";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setBigDecimal(2, kg);
            ps.executeUpdate();
        }
    }

    // Returns the customer's submissions, newest first
    public List<OilSubmission> findByUser(int userId) throws SQLException {
        String sql = "SELECT * FROM oil_submissions WHERE user_id = ? ORDER BY id DESC";
        List<OilSubmission> submissions = new ArrayList<>();
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    submissions.add(new OilSubmission(
                            rs.getInt("id"),
                            rs.getBigDecimal("submitted_kg"),
                            rs.getBigDecimal("verified_kg"),
                            rs.getInt("points_earned"),
                            rs.getString("status"),
                            rs.getTimestamp("submitted_at").toLocalDateTime()));
                }
            }
        }
        return submissions;
    }
}