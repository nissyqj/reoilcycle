package com.reoilcycle.controller;

import com.reoilcycle.model.MonthlySummary;
import com.reoilcycle.model.ReportDao;
import com.reoilcycle.model.ReportGenerator;
import com.reoilcycle.view.RecyclingReportPanel;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class RecyclingReportController {
    private final RecyclingReportPanel view;
    private final ReportDao dao;
    private final ReportGenerator generator;

    public RecyclingReportController(RecyclingReportPanel view, ReportDao dao,
                                     ReportGenerator generator) {
        this.view = view;
        this.dao = dao;
        this.generator = generator;
        view.addGenerateListener(e -> generate());
    }

    private void generate() {
        try {
            List<MonthlySummary> summaries = dao.getMonthlySummaries();
            if (summaries.isEmpty()) {
                view.showError("There is no verified oil to report yet.");
                return;
            }

            File file = view.chooseFile();
            if (file == null) {
                return;
            }
            generator.generate(summaries, file);
            view.showMessage("Report saved to:\n" + file.getAbsolutePath());
        } catch (SQLException e) {
            view.showError("Could not load the report data. Please try again.");
        } catch (IOException e) {
            view.showError("Could not save the file. Please close it in Excel and try again.");
        }
    }
}