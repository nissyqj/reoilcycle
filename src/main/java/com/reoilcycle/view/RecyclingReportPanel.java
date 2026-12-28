package com.reoilcycle.view;

import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class RecyclingReportPanel extends JPanel {
    private static final long serialVersionUID = 1L;

    private final JButton generateButton = new JButton("Generate Excel Report");

    public RecyclingReportPanel() {
        add(new JLabel("Monthly oil collected and reward points distributed:"));
        add(generateButton);
    }

    public void addGenerateListener(ActionListener listener) {
        generateButton.addActionListener(listener);
    }

    // Returns the chosen file, or null if the admin cancels
    public File chooseFile() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("recycling-report.xlsx"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return null;
        }

        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".xlsx")) {
            file = new File(file.getParentFile(), file.getName() + ".xlsx");
        }
        if (file.exists()) {
            int answer = JOptionPane.showConfirmDialog(this,
                    file.getName() + " already exists. Replace it?",
                    "Replace file", JOptionPane.YES_NO_OPTION);
            if (answer != JOptionPane.YES_OPTION) {
                return null;
            }
        }
        return file;
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}