package com.reoilcycle.controller;

import com.reoilcycle.model.Admin;
import com.reoilcycle.model.CustomerDao;
import com.reoilcycle.model.ExcelReportGenerator;
import com.reoilcycle.model.OilSubmissionDao;
import com.reoilcycle.model.OilVerificationDao;
import com.reoilcycle.model.ReportDao;
import com.reoilcycle.model.StandardRewardCalculator;
import com.reoilcycle.model.StatsDao;
import com.reoilcycle.model.User;
import com.reoilcycle.model.UserDao;
import com.reoilcycle.model.WalletDao;
import com.reoilcycle.model.WithdrawalDao;
import com.reoilcycle.view.DashboardView;
import com.reoilcycle.view.HomePanel;
import com.reoilcycle.view.LoginView;
import com.reoilcycle.view.ManageCustomersPanel;
import com.reoilcycle.view.ManageWithdrawalsPanel;
import com.reoilcycle.view.MySubmissionsPanel;
import com.reoilcycle.view.MyWalletPanel;
import com.reoilcycle.view.RecyclingReportPanel;
import com.reoilcycle.view.RewardPointsPanel;
import com.reoilcycle.view.SellOilPanel;
import com.reoilcycle.view.VerifyOilPanel;
import com.reoilcycle.view.WithdrawalHistoryPanel;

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
        HomePanel homePanel = new HomePanel();
        new HomeController(homePanel, () -> new StatsDao().getCustomerStats(user.getId()));
        view.addPage("Home", homePanel);

        SellOilPanel sellOilPanel = new SellOilPanel();
        new SellOilController(sellOilPanel, new OilSubmissionDao(), user);
        view.addPage("Sell Oil", sellOilPanel);

        MySubmissionsPanel submissionsPanel = new MySubmissionsPanel();
        new MySubmissionsController(submissionsPanel, new OilSubmissionDao(), user);
        view.addPage("My Submissions", submissionsPanel);

        MyWalletPanel walletPanel = new MyWalletPanel();
        new MyWalletController(walletPanel, new WalletDao(), new StandardRewardCalculator(), user);
        view.addPage("My Wallet", walletPanel);

        WithdrawalHistoryPanel historyPanel = new WithdrawalHistoryPanel();
        new WithdrawalHistoryController(historyPanel, new WithdrawalDao(), user);
        view.addPage("Withdrawal History", historyPanel);
    }

    private void addAdminPages() {
        HomePanel homePanel = new HomePanel();
        new HomeController(homePanel, () -> new StatsDao().getAdminStats());
        view.addPage("Home", homePanel);

        ManageCustomersPanel customersPanel = new ManageCustomersPanel();
        new ManageCustomersController(customersPanel, new CustomerDao());
        view.addPage("Manage Customers", customersPanel);

        VerifyOilPanel verifyPanel = new VerifyOilPanel();
        new VerifyOilController(verifyPanel, new OilVerificationDao(), new StandardRewardCalculator());
        view.addPage("Verify Oil", verifyPanel);

        RewardPointsPanel pointsPanel = new RewardPointsPanel();
        new RewardPointsController(pointsPanel, new CustomerDao());
        view.addPage("Reward Points", pointsPanel);

        ManageWithdrawalsPanel withdrawalsPanel = new ManageWithdrawalsPanel();
        new ManageWithdrawalsController(withdrawalsPanel, new WithdrawalDao());
        view.addPage("Manage Withdrawals", withdrawalsPanel);

        RecyclingReportPanel reportPanel = new RecyclingReportPanel();
        new RecyclingReportController(reportPanel, new ReportDao(), new ExcelReportGenerator());
        view.addPage("Recycling Report", reportPanel);
    }

    private void logout() {
        view.dispose();
        LoginView loginView = new LoginView();
        new LoginController(loginView, new UserDao());
        loginView.setVisible(true);
    }
}