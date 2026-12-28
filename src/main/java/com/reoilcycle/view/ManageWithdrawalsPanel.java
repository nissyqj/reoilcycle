package com.reoilcycle.view;

import com.reoilcycle.model.Withdrawal;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class ManageWithdrawalsPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static final String[] COLUMNS = {"ID", "Customer", "Date", "Amount (RM)"};

    private final DefaultTableModel tableModel = new DefaultTableModel(COLUMNS, 0);
    private final JTable table = new JTable(tableModel);
    private final JButton approveButton = new JButton("Approve");
    private final JButton rejectButton = new JButton("Reject");

    public ManageWithdrawalsPanel() {
        super(new BorderLayout());
        table.setDefaultEditor(Object.class, null); // read only
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel buttons = new JPanel();
        buttons.add(approveButton);
        buttons.add(rejectButton);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
    }

    public void showWithdrawals(List<Withdrawal> withdrawals) {
        tableModel.setRowCount(0);
        for (Withdrawal w : withdrawals) {
            tableModel.addRow(new Object[] {
                    w.getId(), w.getCustomerName(), w.getRequestedAt().format(DATE), w.getAmount()});
        }
    }

    // Returns the selected withdrawal ID, or -1 if nothing is selected
    public int getSelectedId() {
        int row = table.getSelectedRow();
        return row < 0 ? -1 : (Integer) tableModel.getValueAt(row, 0);
    }

    public boolean confirm(String question) {
        return JOptionPane.showConfirmDialog(this, question, "Confirm",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    public void addApproveListener(ActionListener listener) {
        approveButton.addActionListener(listener);
    }

    public void addRejectListener(ActionListener listener) {
        rejectButton.addActionListener(listener);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}