package com.reoilcycle.view;

import com.reoilcycle.model.User;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class DashboardView extends JFrame {
    private static final long serialVersionUID = 1L;

    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final JPanel menu = new JPanel(new GridLayout(0, 1, 5, 5));
    private final JButton logoutButton = new JButton("Log Out");

    public DashboardView(User user) {
        super("reOILcycle - " + user.getDashboardTitle());

        JLabel title = new JLabel("Welcome, " + user.getFullName());
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        sidebar.add(menu, BorderLayout.NORTH);
        sidebar.add(logoutButton, BorderLayout.SOUTH);

        add(title, BorderLayout.NORTH);
        add(sidebar, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 550);
        setLocationRelativeTo(null);
    }

    // Adds a page and its menu button
    public void addPage(String name, JPanel page) {
        content.add(page, name);
        JButton button = new JButton(name);
        button.addActionListener(e -> cards.show(content, name));
        menu.add(button);
    }

    public void addLogoutListener(ActionListener listener) {
        logoutButton.addActionListener(listener);
    }
}