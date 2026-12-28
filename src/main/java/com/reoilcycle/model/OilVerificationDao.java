package com.reoilcycle.model;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OilVerificationDao {

    public List<PendingSubmission> findPending() throws SQLException {
        String sql = "SELECT s.id, u.full_name, u.phone, s.submitted_kg "
                + "FROM oil_submissions s JOIN users u ON u.id = s.user_id "
                + "WHERE s.status = 'Pending Verification' ORDER BY s.id";
        List<PendingSubmission> pending = new ArrayList<>();
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                pending.add(new PendingSubmission(
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getBigDecimal("submitted_kg")));
            }
        }
        return pending;
    }

    // Saves the verified quantity and adds the points together.
    // Returns false if the submission was already verified.
    public boolean verify(int submissionId, BigDecimal verifiedKg, int points) throws SQLException {
        String updateSubmission = "UPDATE oil_submissions "
                + "SET verified_kg = ?, points_earned = ?, status = 'Verified' "
                + "WHERE id = ? AND status = 'Pending Verification'";
        String addPoints = "UPDATE users SET point_balance = point_balance + ? "
                + "WHERE id = (SELECT user_id FROM oil_submissions WHERE id = ?)";

        try (Connection con = Database.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement submission = con.prepareStatement(updateSubmission);
                 PreparedStatement user = con.prepareStatement(addPoints)) {
                submission.setBigDecimal(1, verifiedKg);
                submission.setInt(2, points);
                submission.setInt(3, submissionId);
                if (submission.executeUpdate() == 0) {
                    con.rollback();
                    return false;
                }

                user.setInt(1, points);
                user.setInt(2, submissionId);
                user.executeUpdate();

                con.commit();
                return true;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }
}