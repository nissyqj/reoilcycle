package com.reoilcycle.model;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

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
}