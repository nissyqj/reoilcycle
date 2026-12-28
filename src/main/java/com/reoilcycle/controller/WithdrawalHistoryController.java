package com.reoilcycle.controller;

import com.reoilcycle.model.User;
import com.reoilcycle.model.WithdrawalDao;
import com.reoilcycle.view.WithdrawalHistoryPanel;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.sql.SQLException;

public class WithdrawalHistoryController {
    private final WithdrawalHistoryPanel view;
    private final WithdrawalDao dao;
    private final User user;

    public WithdrawalHistoryController(WithdrawalHistoryPanel view, WithdrawalDao dao, User user) {
        this.view = view;
        this.dao = dao;
        this.user = user;
        view.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                load();
            }
        });
    }

    private void load() {
        try {
            view.showWithdrawals(dao.findByUser(user.getId()));
        } catch (SQLException e) {
            view.showError("Could not load your withdrawals. Please try again.");
        }
    }
}