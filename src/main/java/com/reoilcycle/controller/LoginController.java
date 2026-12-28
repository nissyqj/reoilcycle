package com.reoilcycle.controller;

import com.reoilcycle.model.User;
import com.reoilcycle.model.UserDao;
import com.reoilcycle.view.DashboardView;
import com.reoilcycle.view.LoginView;
import java.sql.SQLException;

public class LoginController {
    private final LoginView view;
    private final UserDao userDao;

    public LoginController(LoginView view, UserDao userDao) {
        this.view = view;
        this.userDao = userDao;
        view.addLoginListener(e -> login());
    }

    private void login() {
        String username = view.getUsername();
        String password = view.getPassword();

        if (username.isEmpty() || password.isEmpty()) {
            view.showError("Please enter your username and password.");
            return;
        }

        try {
            User user = userDao.login(username, password);
            if (user == null) {
                view.showError("Invalid username or password.");
                return;
            }
            new DashboardView(user).setVisible(true);
            view.dispose();
        } catch (SQLException e) {
            view.showError("Cannot connect to the database. Please check that MySQL is running.");
        }
    }
}