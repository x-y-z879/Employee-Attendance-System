package com.attendance.hr.ui;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

public class DashboardPanel extends JPanel {

    private static final Color BLUE = new Color(37, 99, 235);
    private static final Color SIDEBAR = new Color(30, 41, 59);

    public DashboardPanel(Runnable onLogout) {
        setLayout(new BorderLayout());
        add(buildSidebar(onLogout), BorderLayout.WEST);
        add(buildContent(), BorderLayout.CENTER);
    }

    // القائمة الجانبية
    private JPanel buildSidebar(Runnable onLogout) {
        JPanel side = new JPanel();
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setBackground(SIDEBAR);
        side.setPreferredSize(new Dimension(230, 0));
        side.setBorder(BorderFactory.createEmptyBorder(20, 12, 20, 12));

        JLabel logo = new JLabel("HR Admin");
        logo.setForeground(Color.WHITE);
        logo.setFont(logo.getFont().deriveFont(Font.BOLD, 20f));
        logo.setBorder(BorderFactory.createEmptyBorder(0, 8, 20, 0));
        side.add(logo);

        String[] items = {
                "Dashboard", "Employee Management", "Attendance Records",
                "Attendance Corrections", "Work Schedules", "HR Reports",
                "User & Role Management"
        };
        for (String item : items) {
            side.add(menuButton(item, item.equals("Dashboard")));
            side.add(Box.createVerticalStrut(4));
        }

        side.add(Box.createVerticalGlue());

        JButton logout = menuButton("Logout", false);
        logout.addActionListener(e -> onLogout.run());
        side.add(logout);
        return side;
    }

    private JButton menuButton(String text, boolean active) {
        JButton b = new JButton(text);
        b.setAlignmentX(LEFT_ALIGNMENT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        b.setHorizontalAlignment(JButton.LEFT);
        b.setForeground(Color.WHITE);
        b.setBackground(active ? BLUE : SIDEBAR);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    // المحتوى الرئيسي
    private JPanel buildContent() {
        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(new Color(245, 247, 250));
        content.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        JLabel title = new JLabel("HR Dashboard");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 26f));

        JLabel note = new JLabel("Demo data - will be replaced by real data from the Backend API");
        note.setForeground(new Color(180, 83, 9));

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);
        header.add(title);
        header.add(note);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        content.add(header, BorderLayout.NORTH);

        // بطاقات KPI (أرقام تجريبية)
        JPanel kpis = new JPanel(new GridLayout(1, 5, 16, 0));
        kpis.setOpaque(false);
        kpis.add(kpiCard("Total Employees", "100", BLUE));
        kpis.add(kpiCard("Present Today", "85", new Color(22, 163, 74)));
        kpis.add(kpiCard("Late Today", "8", new Color(217, 119, 6)));
        kpis.add(kpiCard("Absent Today", "7", new Color(220, 38, 38)));
        kpis.add(kpiCard("Pending Corrections", "3", new Color(124, 58, 237)));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(kpis, BorderLayout.NORTH);
        content.add(top, BorderLayout.CENTER);

        return content;
    }

    private JPanel kpiCard(String label, String value, Color color) {
        JPanel card = new JPanel(new GridLayout(2, 1));
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(150, 110));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 0, 0, 0, color),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)));

        JLabel v = new JLabel(value);
        v.setFont(v.getFont().deriveFont(Font.BOLD, 34f));
        v.setForeground(color);

        JLabel l = new JLabel(label);
        l.setForeground(Color.GRAY);

        card.add(v);
        card.add(l);
        return card;
    }
}
