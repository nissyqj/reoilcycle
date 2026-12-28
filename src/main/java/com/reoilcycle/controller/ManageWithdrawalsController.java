package com.reoilcycle.controller;

import com.reoilcycle.model.WithdrawalDao;
import com.reoilcycle.view.ManageWithdrawalsPanel;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.sql.SQLException;

public class ManageWithdrawalsController {
    private final ManageWithdrawalsPanel view;
    private final WithdrawalDao dao;

    public ManageWithdrawalsController(ManageWithdrawalsPanel view, WithdrawalDao dao) {
        this.view = view;
        this.dao = dao;
        view.addApproveListener(e -> process(true));
        view.addRejectListener(e -> process(false));
        view.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                load();
            }
        });
    }

    private void load() {
        try {
            view.showWithdrawals(dao.findPending());
        } catch (SQLException e) {
            view.showError("Could not load the withdrawals. Please try again.");
        }
    }

    private void process(boolean approve) {
        int id = view.getSelectedId();
        if (id < 0) {
            view.showError("Please select a withdrawal first.");
            return;
        }
        if (!view.confirm((approve ? "Approve" : "Reject") + " withdrawal #" + id + "?")) {
            return;
        }

        try {
            boolean done = approve ? dao.approve(id) : dao.reject(id);
            if (done) {
                view.showMessage("Withdrawal #" + id + (approve ? " approved." : " rejected."));
            } else {
                view.showError("This request was already processed, or the balance is not enough.");
            }
            load();
        } catch (SQLException e) {
            view.showError("Could not process the withdrawal. Please try again.");
        }
    }
}