package com.reoilcycle.view;

import com.reoilcycle.model.PendingSubmission;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class VerifyOilPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final String[] COLUMNS = {"ID", "Customer", "Phone", "Submitted (kg)"};

    private final DefaultTableModel tableModel = new DefaultTableModel(COLUMNS, 0);
    private final JTable table = new JTable(tableModel);
    private final JTextField verifiedField = new JTextField(10);
    private final JButton approveButton = new JButton("Approve");

    public VerifyOilPanel() {
        super(new BorderLayout());
        table.setDefaultEditor(Object.class, null); // read only
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Copy the submitted quantity into the box when a row is selected
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            verifiedField.setText(row < 0 ? "" : tableModel.getValueAt(row, 3).toString());
        });

        JPanel form = new JPanel();
        form.add(new JLabel("Verified quantity (kg):"));
        form.add(verifiedField);
        form.add(approveButton);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(form, BorderLayout.SOUTH);
    }

    public void showPending(List<PendingSubmission> pending) {
        table.clearSelection();
        tableModel.setRowCount(0);
        for (PendingSubmission p : pending) {
            tableModel.addRow(new Object[] {
                    p.getId(), p.getCustomerName(), p.getPhone(), p.getSubmittedKg()});
        }
    }

    // Returns the selected submission ID, or -1 if nothing is selected
    public int getSelectedId() {
        int row = table.getSelectedRow();
        return row < 0 ? -1 : (Integer) tableModel.getValueAt(row, 0);
    }

    public String getVerifiedQuantity() {
        return verifiedField.getText().trim();
    }

    public void addApproveListener(ActionListener listener) {
        approveButton.addActionListener(listener);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}