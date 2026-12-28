package com.reoilcycle.model;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.HexFormat;

public class UserDao {

    // Returns the user, or null if the username or password is wrong
    public User login(String username, String password) throws SQLException {
        String sql = "SELECT * FROM users WHERE username = ? AND password_hash = ?";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, hash(password));
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? createUser(rs) : null;
            }
        }
    }

    // Creates a customer account. Returns false if the username is taken.
    public boolean register(String username, String password, String fullName, String phone)
            throws SQLException {
        String sql = "INSERT INTO users (username, password_hash, full_name, phone, role) "
                + "VALUES (?, ?, ?, ?, 'CUSTOMER')";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, hash(password));
            ps.setString(3, fullName);
            ps.setString(4, phone);
            ps.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException e) {
            return false;
        }
    }

    private User createUser(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String username = rs.getString("username");
        String fullName = rs.getString("full_name");
        String phone = rs.getString("phone");

        if ("ADMIN".equals(rs.getString("role"))) {
            return new Admin(id, username, fullName, phone);
        }
        return new Customer(id, username, fullName, phone,
                rs.getInt("point_balance"), rs.getBigDecimal("cash_balance"));
    }

    private String hash(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(bytes);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is not available", e);
        }
    }
}