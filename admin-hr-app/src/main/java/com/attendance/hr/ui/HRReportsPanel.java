package com.attendance.hr.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HRReportsPanel extends JPanel {

    private JComboBox<String> reportType;
    private JTextField startDate;
    private JTextField endDate;

    private DefaultTableModel model;
    private JTable table;

    private JLabel totalLabel;
    private JLabel presentLabel;
    private JLabel lateLabel;
    private JLabel absentLabel;

    public HRReportsPanel() {

        setLayout(new BorderLayout(15, 20));
        setBackground(new Color(241, 245, 249));
        setBorder(new EmptyBorder(30, 35, 30, 35));

        add(buildHeader(), BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(15, 15));
        center.setOpaque(false);

        center.add(buildFilters(), BorderLayout.NORTH);

        JPanel content = new JPanel(new BorderLayout(0, 15));
        content.setOpaque(false);

        content.add(buildStatistics(), BorderLayout.NORTH);
        content.add(buildReportTable(), BorderLayout.CENTER);

        center.add(content, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);
    }

    // HEADER

    private JPanel buildHeader() {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JLabel title = new JLabel("HR Reports");

        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(new Color(30, 41, 59));

        JLabel subtitle = new JLabel(
                "Generate and review employee attendance reports."
        );

        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(100, 116, 139));

        panel.add(title);
        panel.add(Box.createVerticalStrut(7));
        panel.add(subtitle);

        return panel;
    }

    // FILTERS

    private JPanel buildFilters() {

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(226, 232, 240)
                        ),
                        new EmptyBorder(8, 10, 8, 10)
                )
        );

        reportType = new JComboBox<>(new String[]{
                "Daily Attendance",
                "Weekly Attendance",
                "Monthly Attendance",
                "Late Employees",
                "Absence Report",
                "Department Report"
        });

        startDate = new JTextField("2026-12-01", 10);
        endDate = new JTextField("2026-12-03", 10);

        JButton generateButton = createButton(
                "Generate Report",
                new Color(37, 99, 235)
        );

        JButton pdfButton = createButton(
                "Export PDF",
                new Color(220, 38, 38)
        );

        JButton excelButton = createButton(
                "Export Excel",
                new Color(22, 163, 74)
        );

        panel.add(new JLabel("Report Type:"));
        panel.add(reportType);

        panel.add(new JLabel("From:"));
        panel.add(startDate);

        panel.add(new JLabel("To:"));
        panel.add(endDate);

        panel.add(generateButton);
        panel.add(pdfButton);
        panel.add(excelButton);

        generateButton.addActionListener(e -> generateReport());

        pdfButton.addActionListener(e ->
                showMessage("PDF export will be connected in the export phase.")
        );

        excelButton.addActionListener(e ->
                showMessage("Excel export will be connected in the export phase.")
        );

        return panel;
    }

    // STATISTICS

    private JPanel buildStatistics() {

        JPanel panel = new JPanel(new GridLayout(1, 4, 12, 12));
        panel.setOpaque(false);

        totalLabel = new JLabel("100");
        presentLabel = new JLabel("85");
        lateLabel = new JLabel("8");
        absentLabel = new JLabel("7");

        panel.add(statCard("TOTAL EMPLOYEES", totalLabel,
                new Color(37, 99, 235)));

        panel.add(statCard("PRESENT", presentLabel,
                new Color(22, 163, 74)));

        panel.add(statCard("LATE", lateLabel,
                new Color(217, 119, 6)));

        panel.add(statCard("ABSENT", absentLabel,
                new Color(220, 38, 38)));

        return panel;
    }

    private JPanel statCard(
            String title,
            JLabel value,
            Color accent
    ) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                                4, 0, 0, 0, accent
                        ),
                        new EmptyBorder(15, 15, 15, 15)
                )
        );

        JLabel heading = new JLabel(title);

        heading.setFont(new Font("SansSerif", Font.BOLD, 11));
        heading.setForeground(new Color(100, 116, 139));

        value.setFont(new Font("SansSerif", Font.BOLD, 28));
        value.setForeground(accent);

        card.add(heading);
        card.add(Box.createVerticalStrut(10));
        card.add(value);

        return card;
    }

    // REPORT TABLE

    private JPanel buildReportTable() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(226, 232, 240)
                        ),
                        new EmptyBorder(12, 12, 12, 12)
                )
        );

        String[] columns = {
                "Employee ID",
                "Employee Name",
                "Department",
                "Date",
                "Check In",
                "Check Out",
                "Status"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        addDemoData();

        table = new JTable(model);

        table.setRowHeight(38);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));

        table.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );

        table.getTableHeader().setBackground(
                new Color(248, 250, 252)
        );

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    // DEMO DATA

    private void addDemoData() {

        model.addRow(new Object[]{
                "EMP-001", "Ahmed Benali", "IT",
                "2026-12-03", "08:00", "16:00", "Present"
        });

        model.addRow(new Object[]{
                "EMP-002", "Sara Mansouri", "HR",
                "2026-12-03", "08:25", "16:00", "Late"
        });

        model.addRow(new Object[]{
                "EMP-003", "Mohamed Karim", "Finance",
                "2026-12-03", "-", "-", "Absent"
        });

        model.addRow(new Object[]{
                "EMP-004", "Amira Haddad", "Sales",
                "2026-12-03", "08:05", "16:00", "Present"
        });

        model.addRow(new Object[]{
                "EMP-005", "Yacine Boudiaf", "IT",
                "2026-12-03", "08:30", "16:00", "Late"
        });
    }

    // GENERATE REPORT

    private void generateReport() {

        String selectedReport =
                reportType.getSelectedItem().toString();

        if (startDate.getText().trim().isEmpty()
                || endDate.getText().trim().isEmpty()) {

            showMessage("Please enter both dates.");
            return;
        }

        try {

            java.time.LocalDate from =
                    java.time.LocalDate.parse(startDate.getText().trim());

            java.time.LocalDate to =
                    java.time.LocalDate.parse(endDate.getText().trim());

            if (to.isBefore(from)) {
                showMessage("End date cannot be before start date.");
                return;
            }

        } catch (Exception e) {
            showMessage("Use date format YYYY-MM-DD.");
            return;
        }

        // Filter demo data by report type

        model.setRowCount(0);

        if (selectedReport.equals("Late Employees")) {

            addLateRows();

        } else if (selectedReport.equals("Absence Report")) {

            addAbsentRows();

        } else {

            addDemoData();
        }

        updateStatistics();

        showMessage(
                selectedReport + " report generated using demo data."
        );
    }

    private void addLateRows() {

        model.addRow(new Object[]{
                "EMP-002", "Sara Mansouri", "HR",
                "2026-12-03", "08:25", "16:00", "Late"
        });

        model.addRow(new Object[]{
                "EMP-005", "Yacine Boudiaf", "IT",
                "2026-12-03", "08:30", "16:00", "Late"
        });
    }

    private void addAbsentRows() {

        model.addRow(new Object[]{
                "EMP-003", "Mohamed Karim", "Finance",
                "2026-12-03", "-", "-", "Absent"
        });
    }

    private void updateStatistics() {

        int total = model.getRowCount();
        int present = 0;
        int late = 0;
        int absent = 0;

        for (int i = 0; i < total; i++) {

            String status = model.getValueAt(i, 6).toString();

            if (status.equals("Present")) {
                present++;
            } else if (status.equals("Late")) {
                late++;
            } else if (status.equals("Absent")) {
                absent++;
            }
        }

        totalLabel.setText(String.valueOf(total));
        presentLabel.setText(String.valueOf(present));
        lateLabel.setText(String.valueOf(late));
        absentLabel.setText(String.valueOf(absent));
    }

    // HELPERS

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setBackground(color);
        button.setForeground(Color.WHITE);

        button.setFont(
                new Font("SansSerif", Font.BOLD, 11)
        );

        button.setFocusPainted(false);

        button.setBorder(
                new EmptyBorder(9, 12, 9, 12)
        );

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    private void showMessage(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "HR Reports",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}