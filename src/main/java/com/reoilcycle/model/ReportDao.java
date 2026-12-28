package com.reoilcycle.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReportDao {

    // Totals of verified oil and points for each month of submission
    public List<MonthlySummary> getMonthlySummaries() throws SQLException {
        String sql = "SELECT DATE_FORMAT(submitted_at, '%Y-%m') AS report_month, "
                + "SUM(verified_kg) AS total_kg, SUM(points_earned) AS total_points "
                + "FROM oil_submissions WHERE status = 'Verified' "
                + "GROUP BY report_month ORDER BY report_month";
        List<MonthlySummary> summaries = new ArrayList<>();
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                summaries.add(new MonthlySummary(
                        rs.getString("report_month"),
                        rs.getBigDecimal("total_kg"),
                        rs.getInt("total_points")));
            }
        }
        return summaries;
    }
}