package com.reoilcycle;

import com.reoilcycle.controller.LoginController;
import com.reoilcycle.model.UserDao;
import com.reoilcycle.view.LoginView;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginView view = new LoginView();
            new LoginController(view, new UserDao());
            view.setVisible(true);
        });
    }
}