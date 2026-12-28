package com.reoilcycle.controller;

import com.reoilcycle.model.OilSubmissionDao;
import com.reoilcycle.model.User;
import com.reoilcycle.view.MySubmissionsPanel;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.sql.SQLException;

public class MySubmissionsController {
    private final MySubmissionsPanel view;
    private final OilSubmissionDao dao;
    private final User user;

    public MySubmissionsController(MySubmissionsPanel view, OilSubmissionDao dao, User user) {
        this.view = view;
        this.dao = dao;
        this.user = user;

        // Reload the table every time the page is opened
        view.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                load();
            }
        });
    }

    private void load() {
        try {
            view.showSubmissions(dao.findByUser(user.getId()));
        } catch (SQLException e) {
            view.showError("Could not load your submissions. Please try again.");
        }
    }
}