package com.reoilcycle.view;

import com.reoilcycle.model.OilSubmission;
import java.awt.BorderLayout;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class MySubmissionsPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static final String[] COLUMNS =
            {"ID", "Date", "Submitted (kg)", "Verified (kg)", "Points", "Status"};

    private final DefaultTableModel tableModel = new DefaultTableModel(COLUMNS, 0);
    private final JTable table = new JTable(tableModel);

    public MySubmissionsPanel() {
        super(new BorderLayout());
        table.setDefaultEditor(Object.class, null); // read only
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void showSubmissions(List<OilSubmission> submissions) {
        tableModel.setRowCount(0);
        for (OilSubmission s : submissions) {
            tableModel.addRow(new Object[] {
                    s.getId(),
                    s.getSubmittedAt().format(DATE),
                    s.getSubmittedKg(),
                    s.getVerifiedKg() == null ? "-" : s.getVerifiedKg(),
                    s.getPointsEarned(),
                    s.getStatus()});
        }
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}