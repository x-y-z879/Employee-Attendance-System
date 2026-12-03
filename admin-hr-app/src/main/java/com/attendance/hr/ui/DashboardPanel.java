package com.attendance.hr.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardPanel extends JPanel {

    private CardLayout cardLayout;
    private JPanel pages;
    private JButton activeButton;

    private static final Color NAVY = new Color(23, 37, 84);
    private static final Color SIDEBAR_TEXT = new Color(203, 213, 225);
    private static final Color ACTIVE_BLUE = new Color(37, 99, 235);
    private static final Color BACKGROUND = new Color(241, 245, 249);
    private static final Color WHITE = Color.WHITE;

    public DashboardPanel(Runnable onLogout) {

        setLayout(new BorderLayout());
        setBackground(BACKGROUND);

        cardLayout = new CardLayout();
        pages = new JPanel(cardLayout);
        pages.setBackground(BACKGROUND);

        // 1. Dashboard
        pages.add(buildContent(), "Dashboard");

        // 2. Employee Management
        pages.add(
                new EmployeePanel(),
                "Employee Management"
        );

        // 3. Attendance Records
        pages.add(
                new AttendancePanel(),
                "Attendance Records"
        );

        // 4. Attendance Corrections
        pages.add(
                new AttendanceCorrectionsPanel(),
                "Attendance Corrections"
        );

        // 5. Work Schedules
        pages.add(
                new WorkSchedulesPanel(),
                "Work Schedules"
        );

        // 6. HR Reports
        pages.add(
                new HRReportsPanel(),
                "HR Reports"
        );

        // 7. User & Role Management
        pages.add(
                new UserRolePanel(),
                "User & Role Management"
        );

        add(buildSidebar(onLogout), BorderLayout.WEST);
        add(pages, BorderLayout.CENTER);

        cardLayout.show(pages, "Dashboard");
    }

    // =====================================
    // SIDEBAR
    // =====================================

    private JPanel buildSidebar(Runnable onLogout) {

        JPanel sidebar = new JPanel();

        sidebar.setLayout(
                new BoxLayout(sidebar, BoxLayout.Y_AXIS)
        );

        sidebar.setBackground(NAVY);
        sidebar.setPreferredSize(new Dimension(255, 0));

        sidebar.setBorder(
                new EmptyBorder(25, 15, 20, 15)
        );

        JPanel logoPanel = new JPanel();

        logoPanel.setLayout(
                new BoxLayout(logoPanel, BoxLayout.Y_AXIS)
        );

        logoPanel.setOpaque(false);
        logoPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel logo = new JLabel("HR ADMIN");

        logo.setFont(
                new Font("SansSerif", Font.BOLD, 23)
        );

        logo.setForeground(WHITE);

        JLabel subtitle = new JLabel(
                "Employee Attendance System"
        );

        subtitle.setFont(
                new Font("SansSerif", Font.PLAIN, 11)
        );

        subtitle.setForeground(SIDEBAR_TEXT);

        logoPanel.add(logo);
        logoPanel.add(Box.createVerticalStrut(6));
        logoPanel.add(subtitle);

        sidebar.add(logoPanel);
        sidebar.add(Box.createVerticalStrut(35));

        JLabel menuLabel = new JLabel("MAIN MENU");

        menuLabel.setFont(
                new Font("SansSerif", Font.BOLD, 11)
        );

        menuLabel.setForeground(
                new Color(148, 163, 184)
        );

        menuLabel.setBorder(
                new EmptyBorder(0, 10, 12, 0)
        );

        menuLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(menuLabel);

        String[][] items = {
                {"Dashboard", "▦"},
                {"Employee Management", "♙"},
                {"Attendance Records", "▤"},
                {"Attendance Corrections", "✓"},
                {"Work Schedules", "◷"},
                {"HR Reports", "▥"},
                {"User & Role Management", "⚙"}
        };

        for (String[] item : items) {

            String pageName = item[0];
            String icon = item[1];

            JButton button = menuButton(
                    icon + "    " + pageName,
                    pageName.equals("Dashboard")
            );

            button.addActionListener(
                    e -> showPage(pageName, button)
            );

            if (pageName.equals("Dashboard")) {
                activeButton = button;
            }

            sidebar.add(button);
            sidebar.add(Box.createVerticalStrut(7));
        }

        sidebar.add(Box.createVerticalGlue());

        JSeparator separator = new JSeparator();

        separator.setForeground(
                new Color(51, 65, 85)
        );

        separator.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 1)
        );

        sidebar.add(separator);
        sidebar.add(Box.createVerticalStrut(15));

        JButton logout = menuButton(
                "↪    Logout",
                false
        );

        logout.setForeground(
                new Color(252, 165, 165)
        );

        logout.addActionListener(
                e -> onLogout.run()
        );

        sidebar.add(logout);

        return sidebar;
    }

    // =====================================
    // MENU BUTTON
    // =====================================

    private JButton menuButton(
            String text,
            boolean active
    ) {

        JButton button = new JButton(text);

        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45)
        );

        button.setPreferredSize(
                new Dimension(225, 45)
        );

        button.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        button.setFont(
                new Font("SansSerif", Font.BOLD, 13)
        );

        button.setForeground(WHITE);

        button.setBackground(
                active ? ACTIVE_BLUE : NAVY
        );

        button.setBorder(
                new EmptyBorder(0, 13, 0, 8)
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // =====================================
    // NAVIGATION
    // =====================================

    private void showPage(
            String pageName,
            JButton selectedButton
    ) {

        cardLayout.show(pages, pageName);

        if (activeButton != null) {
            activeButton.setBackground(NAVY);
        }

        selectedButton.setBackground(ACTIVE_BLUE);

        activeButton = selectedButton;
    }

    // =====================================
    // DASHBOARD CONTENT
    // =====================================

    private JPanel buildContent() {

        JPanel content = new JPanel(
                new BorderLayout(20, 25)
        );

        content.setBackground(BACKGROUND);

        content.setBorder(
                new EmptyBorder(30, 35, 30, 35)
        );

        JPanel header = new JPanel(new BorderLayout());

        header.setOpaque(false);

        JPanel titlePanel = new JPanel();

        titlePanel.setLayout(
                new BoxLayout(titlePanel, BoxLayout.Y_AXIS)
        );

        titlePanel.setOpaque(false);

        JLabel title = new JLabel("HR Dashboard");

        title.setFont(
                new Font("SansSerif", Font.BOLD, 29)
        );

        title.setForeground(
                new Color(30, 41, 59)
        );

        JLabel subtitle = new JLabel(
                "Welcome to your employee attendance management system."
        );

        subtitle.setFont(
                new Font("SansSerif", Font.PLAIN, 13)
        );

        subtitle.setForeground(
                new Color(100, 116, 139)
        );

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(7));
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        JLabel demoNote = new JLabel(
                "DEMO DATA - Backend not connected"
        );

        demoNote.setOpaque(true);

        demoNote.setBackground(
                new Color(254, 243, 199)
        );

        demoNote.setForeground(
                new Color(146, 64, 14)
        );

        demoNote.setFont(
                new Font("SansSerif", Font.BOLD, 11)
        );

        demoNote.setBorder(
                new EmptyBorder(9, 12, 9, 12)
        );

        header.add(demoNote, BorderLayout.EAST);

        content.add(header, BorderLayout.NORTH);

        JPanel kpis = new JPanel(
                new GridLayout(1, 5, 15, 15)
        );

        kpis.setOpaque(false);

        kpis.add(
                kpiCard(
                        "TOTAL EMPLOYEES",
                        "100",
                        new Color(37, 99, 235)
                )
        );

        kpis.add(
                kpiCard(
                        "PRESENT TODAY",
                        "85",
                        new Color(22, 163, 74)
                )
        );

        kpis.add(
                kpiCard(
                        "LATE TODAY",
                        "8",
                        new Color(217, 119, 6)
                )
        );

        kpis.add(
                kpiCard(
                        "ABSENT TODAY",
                        "7",
                        new Color(220, 38, 38)
                )
        );

        kpis.add(
                kpiCard(
                        "PENDING CORRECTIONS",
                        "3",
                        new Color(124, 58, 237)
                )
        );

        JPanel center = new JPanel(new BorderLayout());

        center.setOpaque(false);

        center.add(kpis, BorderLayout.NORTH);

        JPanel information = new JPanel();

        information.setLayout(
                new BoxLayout(information, BoxLayout.Y_AXIS)
        );

        information.setBackground(WHITE);

        information.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(226, 232, 240)
                        ),
                        new EmptyBorder(20, 20, 20, 20)
                )
        );

        JLabel overviewTitle = new JLabel(
                "System Overview"
        );

        overviewTitle.setFont(
                new Font("SansSerif", Font.BOLD, 18)
        );

        overviewTitle.setForeground(
                new Color(30, 41, 59)
        );

        JLabel description = new JLabel(
                "Use the sidebar to manage employees, attendance, schedules and HR reports."
        );

        description.setFont(
                new Font("SansSerif", Font.PLAIN, 13)
        );

        description.setForeground(
                new Color(100, 116, 139)
        );

        information.add(overviewTitle);
        information.add(Box.createVerticalStrut(12));
        information.add(description);

        JPanel lowerPanel = new JPanel(new BorderLayout());

        lowerPanel.setOpaque(false);

        lowerPanel.setBorder(
                new EmptyBorder(25, 0, 0, 0)
        );

        lowerPanel.add(
                information,
                BorderLayout.CENTER
        );

        center.add(
                lowerPanel,
                BorderLayout.CENTER
        );

        content.add(center, BorderLayout.CENTER);

        return content;
    }

    // =====================================
    // KPI CARD
    // =====================================

    private JPanel kpiCard(
            String label,
            String value,
            Color accent
    ) {

        JPanel card = new JPanel();

        card.setLayout(
                new BoxLayout(card, BoxLayout.Y_AXIS)
        );

        card.setBackground(WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                                4, 0, 0, 0, accent
                        ),
                        new EmptyBorder(17, 14, 17, 10)
                )
        );

        JLabel title = new JLabel(label);

        title.setFont(
                new Font("SansSerif", Font.BOLD, 10)
        );

        title.setForeground(
                new Color(100, 116, 139)
        );

        JLabel number = new JLabel(value);

        number.setFont(
                new Font("SansSerif", Font.BOLD, 32)
        );

        number.setForeground(accent);

        card.add(title);
        card.add(Box.createVerticalStrut(15));
        card.add(number);

        return card;
    }

    // =====================================
    // PLACEHOLDER PAGE
    // =====================================

    private JPanel placeholderPage(String pageName) {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(BACKGROUND);

        panel.setBorder(
                new EmptyBorder(35, 35, 35, 35)
        );

        JLabel title = new JLabel(pageName);

        title.setFont(
                new Font("SansSerif", Font.BOLD, 28)
        );

        title.setForeground(
                new Color(30, 41, 59)
        );

        panel.add(title, BorderLayout.NORTH);

        return panel;
    }
}