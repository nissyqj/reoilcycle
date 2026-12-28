package com.reoilcycle.controller;

import com.reoilcycle.model.Admin;
import com.reoilcycle.model.OilSubmissionDao;
import com.reoilcycle.model.User;
import com.reoilcycle.model.UserDao;
import com.reoilcycle.view.DashboardView;
import com.reoilcycle.view.LoginView;
import com.reoilcycle.view.SellOilPanel;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class DashboardController {
    private final DashboardView view;
    private final User user;

    public DashboardController(User user) {
        this.user = user;
        view = new DashboardView(user);
        if (user instanceof Admin) {
            addAdminPages();
        } else {
            addCustomerPages();
        }
        view.addLogoutListener(e -> logout());
    }

    public void show() {
        view.setVisible(true);
    }

    private void addCustomerPages() {
        view.addPage("Home", comingSoon("Home"));

        SellOilPanel sellOilPanel = new SellOilPanel();
        new SellOilController(sellOilPanel, new OilSubmissionDao(), user);
        view.addPage("Sell Oil", sellOilPanel);

        view.addPage("My Submissions", comingSoon("My Submissions"));
        view.addPage("My Wallet", comingSoon("My Wallet"));
        view.addPage("Withdrawal History", comingSoon("Withdrawal History"));
    }

    private void addAdminPages() {
        view.addPage("Home", comingSoon("Home"));
        view.addPage("Manage Customers", comingSoon("Manage Customers"));
        view.addPage("Verify Oil", comingSoon("Verify Oil"));
        view.addPage("Reward Points", comingSoon("Reward Points"));
        view.addPage("Manage Withdrawals", comingSoon("Manage Withdrawals"));
        view.addPage("Recycling Report", comingSoon("Recycling Report"));
    }

    // Temporary page until the real one is ready
    private JPanel comingSoon(String name) {
        JPanel panel = new JPanel();
        panel.add(new JLabel(name + " - coming soon"));
        return panel;
    }

    private void logout() {
        view.dispose();
        LoginView loginView = new LoginView();
        new LoginController(loginView, new UserDao());
        loginView.setVisible(true);
    }
}