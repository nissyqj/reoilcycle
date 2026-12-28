package com.reoilcycle.controller;

import com.reoilcycle.model.RewardCalculator;
import com.reoilcycle.model.User;
import com.reoilcycle.model.WalletDao;
import com.reoilcycle.view.MyWalletPanel;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.math.BigDecimal;
import java.sql.SQLException;

public class MyWalletController {
    private final MyWalletPanel view;
    private final WalletDao dao;
    private final RewardCalculator calculator;
    private final User user;

    public MyWalletController(MyWalletPanel view, WalletDao dao,
                              RewardCalculator calculator, User user) {
        this.view = view;
        this.dao = dao;
        this.calculator = calculator;
        this.user = user;
        view.addConvertListener(e -> convert());
        view.addWithdrawListener(e -> withdraw());
        view.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                load();
            }
        });
    }

    private void load() {
        try {
            view.showWallet(dao.findWallet(user.getId()));
        } catch (SQLException e) {
            view.showError("Could not load your wallet. Please try again.");
        }
    }

    private void convert() {
        int points;
        try {
            points = Integer.parseInt(view.getPoints());
        } catch (NumberFormatException e) {
            view.showError("Please enter a whole number of points, for example 100");
            return;
        }
        if (points <= 0) {
            view.showError("Points must be more than 0.");
            return;
        }

        try {
            BigDecimal amount = calculator.pointsToCash(points);
            if (dao.convertPoints(user.getId(), points, amount)) {
                view.clearForms();
                view.showMessage(points + " points converted to RM " + amount);
            } else {
                view.showError("You do not have enough points.");
            }
            load();
        } catch (SQLException e) {
            view.showError("Could not convert your points. Please try again.");
        }
    }

    private void withdraw() {
        BigDecimal amount;
        try {
            amount = new BigDecimal(view.getAmount());
        } catch (NumberFormatException e) {
            view.showError("Please enter a valid amount, for example 5.00");
            return;
        }
        if (amount.signum() <= 0 || amount.scale() > 2) {
            view.showError("Amount must be more than 0, with at most 2 decimal places.");
            return;
        }

        try {
            if (dao.requestWithdrawal(user.getId(), amount)) {
                view.clearForms();
                view.showMessage("Request sent! Status: Pending Approval");
            } else {
                view.showError("The amount is more than your available balance.");
            }
            load();
        } catch (SQLException e) {
            view.showError("Could not send your request. Please try again.");
        }
    }
}