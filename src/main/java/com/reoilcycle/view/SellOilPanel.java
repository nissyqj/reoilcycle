package com.reoilcycle.view;

import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class SellOilPanel extends JPanel {
    private static final long serialVersionUID = 1L;

    private final JTextField quantityField = new JTextField(10);
    private final JButton submitButton = new JButton("Submit");

    public SellOilPanel() {
        add(new JLabel("Used cooking oil (kg):"));
        add(quantityField);
        add(submitButton);
    }

    public String getQuantity() {
        return quantityField.getText().trim();
    }

    public void clearQuantity() {
        quantityField.setText("");
    }

    public void addSubmitListener(ActionListener listener) {
        submitButton.addActionListener(listener);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}