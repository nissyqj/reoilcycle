package com.reoilcycle.view;

import com.reoilcycle.model.Customer;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class RewardPointsPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final String[] COLUMNS =
            {"ID", "Customer", "Reward Points", "Cash Balance (RM)"};

    private final DefaultTableModel tableModel = new DefaultTableModel(COLUMNS, 0);
    private final JTable table = new JTable(tableModel);

    public RewardPointsPanel() {
        super(new BorderLayout());
        table.setDefaultEditor(Object.class, null); // read only
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void showCustomers(List<Customer> customers) {
        tableModel.setRowCount(0);
        for (Customer c : customers) {
            tableModel.addRow(new Object[] {
                    c.getId(), c.getFullName(), c.getPointBalance(), c.getCashBalance()});
        }
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}