package com.reoilcycle.view;

import com.reoilcycle.model.Customer;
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

public class ManageCustomersPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final String[] COLUMNS = {"ID", "Username", "Full Name", "Phone"};

    private final DefaultTableModel tableModel = new DefaultTableModel(COLUMNS, 0);
    private final JTable table = new JTable(tableModel);
    private final JTextField nameField = new JTextField(18);
    private final JTextField phoneField = new JTextField(12);
    private final JButton saveButton = new JButton("Save Changes");

    public ManageCustomersPanel() {
        super(new BorderLayout());
        table.setDefaultEditor(Object.class, null); // read only
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> fillForm());

        JPanel form = new JPanel();
        form.add(new JLabel("Full name:"));
        form.add(nameField);
        form.add(new JLabel("Phone:"));
        form.add(phoneField);
        form.add(saveButton);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(form, BorderLayout.SOUTH);
    }

    // Copies the selected customer into the text boxes
    private void fillForm() {
        int row = table.getSelectedRow();
        nameField.setText(row < 0 ? "" : (String) tableModel.getValueAt(row, 2));
        phoneField.setText(row < 0 ? "" : (String) tableModel.getValueAt(row, 3));
    }

    public void showCustomers(List<Customer> customers) {
        table.clearSelection();
        tableModel.setRowCount(0);
        for (Customer c : customers) {
            tableModel.addRow(new Object[] {
                    c.getId(), c.getUsername(), c.getFullName(), c.getPhone()});
        }
    }

    // Returns the selected customer ID, or -1 if nothing is selected
    public int getSelectedId() {
        int row = table.getSelectedRow();
        return row < 0 ? -1 : (Integer) tableModel.getValueAt(row, 0);
    }

    public String getFullName() {
        return nameField.getText().trim();
    }

    public String getPhone() {
        return phoneField.getText().trim();
    }

    public void addSaveListener(ActionListener listener) {
        saveButton.addActionListener(listener);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}