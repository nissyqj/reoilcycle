package com.reoilcycle.controller;

import com.reoilcycle.model.OilVerificationDao;
import com.reoilcycle.model.RewardCalculator;
import com.reoilcycle.view.VerifyOilPanel;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.math.BigDecimal;
import java.sql.SQLException;

public class VerifyOilController {
    private static final BigDecimal MAX_KG = new BigDecimal("1000");

    private final VerifyOilPanel view;
    private final OilVerificationDao dao;
    private final RewardCalculator calculator;

    public VerifyOilController(VerifyOilPanel view, OilVerificationDao dao,
                               RewardCalculator calculator) {
        this.view = view;
        this.dao = dao;
        this.calculator = calculator;
        view.addApproveListener(e -> approve());
        view.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                load();
            }
        });
    }

    private void load() {
        try {
            view.showPending(dao.findPending());
        } catch (SQLException e) {
            view.showError("Could not load the submissions. Please try again.");
        }
    }

    private void approve() {
        int id = view.getSelectedId();
        if (id < 0) {
            view.showError("Please select a submission first.");
            return;
        }

        BigDecimal kg;
        try {
            kg = new BigDecimal(view.getVerifiedQuantity());
        } catch (NumberFormatException e) {
            view.showError("Please enter a valid number, for example 2.5");
            return;
        }
        if (kg.signum() <= 0 || kg.compareTo(MAX_KG) > 0 || kg.scale() > 2) {
            view.showError("Enter 0.01 to 1000 kg, with at most 2 decimal places.");
            return;
        }

        try {
            int points = calculator.calculatePoints(kg);
            if (dao.verify(id, kg, points)) {
                view.showMessage("Verified! " + points + " points added to the customer.");
            } else {
                view.showError("This submission was already verified.");
            }
            load();
        } catch (SQLException e) {
            view.showError("Could not verify the submission. Please try again.");
        }
    }
}