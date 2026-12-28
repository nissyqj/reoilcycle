package com.reoilcycle.view;

import com.reoilcycle.model.User;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class DashboardView extends JFrame {
    private static final long serialVersionUID = 1L;

    public DashboardView(User user) {
        super("reOILcycle - " + user.getDashboardTitle());

        JLabel welcome = new JLabel("Welcome, " + user.getFullName(), SwingConstants.CENTER);
        welcome.setFont(new Font("SansSerif", Font.BOLD, 22));
        add(welcome);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 450);
        setLocationRelativeTo(null);
    }
}