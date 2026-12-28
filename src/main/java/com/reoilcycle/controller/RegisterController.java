package com.reoilcycle.controller;

import com.reoilcycle.model.UserDao;
import com.reoilcycle.view.RegisterView;
import java.sql.SQLException;

public class RegisterController {
    private static final int MIN_PASSWORD_LENGTH = 6;

    private final RegisterView view;
    private final UserDao userDao;

    public RegisterController(RegisterView view, UserDao userDao) {
        this.view = view;
        this.userDao = userDao;
        view.addRegisterListener(e -> register());
    }

    private void register() {
        String error = findError();
        if (error != null) {
            view.showError(error);
            return;
        }

        try {
            boolean created = userDao.register(view.getUsername(), view.getPassword(),
                    view.getFullName(), view.getPhone());
            if (created) {
                view.showMessage("Account created! You can log in now.");
                view.dispose();
            } else {
                view.showError("This username is already taken.");
            }
        } catch (SQLException e) {
            view.showError("Could not create the account. Please try again.");
        }
    }

    // Returns the first problem in the form, or null if everything is valid
    private String findError() {
        if (view.getFullName().isEmpty() || view.getFullName().length() > 100) {
            return "Full name must have 1 to 100 characters.";
        }
        if (!view.getPhone().matches("[0-9]{9,15}")) {
            return "Phone must have 9 to 15 digits, for example 0123456789";
        }
        if (!view.getUsername().matches("[A-Za-z0-9_]{3,50}")) {
            return "Username must have 3 to 50 letters, numbers or underscores.";
        }
        if (view.getPassword().length() < MIN_PASSWORD_LENGTH) {
            return "Password must have at least 6 characters.";
        }
        if (!view.getPassword().equals(view.getConfirmPassword())) {
            return "The passwords do not match.";
        }
        return null;
    }
}