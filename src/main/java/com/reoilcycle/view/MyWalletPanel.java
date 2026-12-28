package com.reoilcycle.view;

import com.reoilcycle.model.Wallet;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class MyWalletPanel extends JPanel {
    private static final long serialVersionUID = 1L;

    private final JLabel pointsLabel = new JLabel();
    private final JLabel cashLabel = new JLabel();
    private final JLabel pendingLabel = new JLabel();
    private final JLabel availableLabel = new JLabel();
    private final JTextField pointsField = new JTextField(10);
    private final JTextField amountField = new JTextField(10);
    private final JButton convertButton = new JButton("Convert");
    private final JButton withdrawButton = new JButton("Request Withdrawal");

    public MyWalletPanel() {
        super(new BorderLayout());

        JPanel balances = new JPanel(new GridLayout(0, 2, 10, 10));
        balances.setBorder(BorderFactory.createTitledBorder("Balance"));
        balances.add(new JLabel("Reward points"));
        balances.add(pointsLabel);
        balances.add(new JLabel("Cash balance"));
        balances.add(cashLabel);
        balances.add(new JLabel("Waiting for approval"));
        balances.add(pendingLabel);
        balances.add(new JLabel("Available to withdraw"));
        balances.add(availableLabel);

        JPanel convertForm = new JPanel();
        convertForm.setBorder(BorderFactory.createTitledBorder("Convert points (100 points = RM1)"));
        convertForm.add(new JLabel("Points:"));
        convertForm.add(pointsField);
        convertForm.add(convertButton);

        JPanel withdrawForm = new JPanel();
        withdrawForm.setBorder(BorderFactory.createTitledBorder("Withdraw cash"));
        withdrawForm.add(new JLabel("Amount (RM):"));
        withdrawForm.add(amountField);
        withdrawForm.add(withdrawButton);

        JPanel page = new JPanel(new GridLayout(0, 1, 10, 10));
        page.add(balances);
        page.add(convertForm);
        page.add(withdrawForm);
        add(page, BorderLayout.NORTH);
    }

    public void showWallet(Wallet wallet) {
        pointsLabel.setText(String.valueOf(wallet.getPoints()));
        cashLabel.setText("RM " + wallet.getCashBalance());
        pendingLabel.setText("RM " + wallet.getPendingCash());
        availableLabel.setText("RM " + wallet.getAvailableCash());
    }

    public String getPoints() {
        return pointsField.getText().trim();
    }

    public String getAmount() {
        return amountField.getText().trim();
    }

    public void clearForms() {
        pointsField.setText("");
        amountField.setText("");
    }

    public void addConvertListener(ActionListener listener) {
        convertButton.addActionListener(listener);
    }

    public void addWithdrawListener(ActionListener listener) {
        withdrawButton.addActionListener(listener);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}