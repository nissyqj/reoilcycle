package com.reoilcycle.controller;

import com.reoilcycle.model.CustomerDao;
import com.reoilcycle.view.RewardPointsPanel;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.sql.SQLException;

public class RewardPointsController {
    private final RewardPointsPanel view;
    private final CustomerDao dao;

    public RewardPointsController(RewardPointsPanel view, CustomerDao dao) {
        this.view = view;
        this.dao = dao;
        view.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                load();
            }
        });
    }

    private void load() {
        try {
            view.showCustomers(dao.findAll());
        } catch (SQLException e) {
            view.showError("Could not load the reward points. Please try again.");
        }
    }
}