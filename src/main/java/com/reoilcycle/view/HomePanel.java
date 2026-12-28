package com.reoilcycle.view;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class HomePanel extends JPanel {
    private static final long serialVersionUID = 1L;

    private final JPanel statsPanel = new JPanel(new GridLayout(0, 2, 20, 15));

    public HomePanel() {
        super(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(statsPanel, BorderLayout.NORTH);
    }

    public void showStats(Map<String, String> stats) {
        statsPanel.removeAll();
        for (Map.Entry<String, String> stat : stats.entrySet()) {
            JLabel value = new JLabel(stat.getValue());
            value.setFont(new Font("SansSerif", Font.BOLD, 20));
            statsPanel.add(new JLabel(stat.getKey()));
            statsPanel.add(value);
        }
        statsPanel.revalidate();
        statsPanel.repaint();
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}