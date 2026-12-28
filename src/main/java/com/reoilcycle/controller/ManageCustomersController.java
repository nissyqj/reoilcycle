package com.reoilcycle.controller;

import com.reoilcycle.model.CustomerDao;
import com.reoilcycle.view.ManageCustomersPanel;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.sql.SQLException;

public class ManageCustomersController {
    private static final int MAX_NAME_LENGTH = 100;

    private final ManageCustomersPanel view;
    private final CustomerDao dao;

    public ManageCustomersController(ManageCustomersPanel view, CustomerDao dao) {
        this.view = view;
        this.dao = dao;
        view.addSaveListener(e -> save());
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
            view.showError("Could not load the customers. Please try again.");
        }
    }

    private void save() {
        int id = view.getSelectedId();
        String fullName = view.getFullName();
        String phone = view.getPhone();

        if (id < 0) {
            view.showError("Please select a customer first.");
            return;
        }
        if (fullName.isEmpty() || fullName.length() > MAX_NAME_LENGTH) {
            view.showError("Full name must have 1 to 100 characters.");
            return;
        }
        if (!phone.matches("[0-9]{9,15}")) {
            view.showError("Phone must have 9 to 15 digits, for example 0123456789");
            return;
        }

        try {
            dao.updateDetails(id, fullName, phone);
            view.showMessage("Customer details updated.");
            load();
        } catch (SQLException e) {
            view.showError("Could not save the changes. Please try again.");
        }
    }
}