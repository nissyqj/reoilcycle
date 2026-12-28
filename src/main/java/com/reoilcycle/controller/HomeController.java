package com.reoilcycle.controller;

import com.reoilcycle.model.StatsProvider;
import com.reoilcycle.view.HomePanel;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.sql.SQLException;

public class HomeController {
    private final HomePanel view;
    private final StatsProvider provider;

    public HomeController(HomePanel view, StatsProvider provider) {
        this.view = view;
        this.provider = provider;
        view.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                load();
            }
        });
        load(); // Home is the first page, so load it immediately
    }

    private void load() {
        try {
            view.showStats(provider.load());
        } catch (SQLException e) {
            view.showError("Could not load the dashboard. Please try again.");
        }
    }
}