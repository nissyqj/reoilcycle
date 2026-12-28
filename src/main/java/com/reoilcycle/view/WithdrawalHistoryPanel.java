package com.reoilcycle.view;

import com.reoilcycle.model.Withdrawal;
import java.awt.BorderLayout;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class WithdrawalHistoryPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static final String[] COLUMNS = {"ID", "Date", "Amount (RM)", "Status"};

    private final DefaultTableModel tableModel = new DefaultTableModel(COLUMNS, 0);
    private final JTable table = new JTable(tableModel);

    public WithdrawalHistoryPanel() {
        super(new BorderLayout());
        table.setDefaultEditor(Object.class, null); // read only
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void showWithdrawals(List<Withdrawal> withdrawals) {
        tableModel.setRowCount(0);
        for (Withdrawal w : withdrawals) {
            tableModel.addRow(new Object[] {
                    w.getId(), w.getRequestedAt().format(DATE), w.getAmount(), w.getStatus()});
        }
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}