package com.reoilcycle.controller;

import com.reoilcycle.model.OilSubmissionDao;
import com.reoilcycle.model.User;
import com.reoilcycle.view.SellOilPanel;
import java.math.BigDecimal;
import java.sql.SQLException;

public class SellOilController {
    private static final BigDecimal MAX_KG = new BigDecimal("1000");

    private final SellOilPanel view;
    private final OilSubmissionDao dao;
    private final User user;

    public SellOilController(SellOilPanel view, OilSubmissionDao dao, User user) {
        this.view = view;
        this.dao = dao;
        this.user = user;
        view.addSubmitListener(e -> submit());
    }

    private void submit() {
        BigDecimal kg;
        try {
            kg = new BigDecimal(view.getQuantity());
        } catch (NumberFormatException e) {
            view.showError("Please enter a valid number, for example 2.5");
            return;
        }

        if (kg.signum() <= 0 || kg.compareTo(MAX_KG) > 0) {
            view.showError("Quantity must be more than 0 and not more than 1000 kg.");
            return;
        }
        if (kg.scale() > 2) {
            view.showError("Please use at most 2 decimal places.");
            return;
        }

        try {
            dao.create(user.getId(), kg);
            view.clearQuantity();
            view.showMessage("Submitted! Status: Pending Verification");
        } catch (SQLException e) {
            view.showError("Could not save your submission. Please try again.");
        }
    }
}