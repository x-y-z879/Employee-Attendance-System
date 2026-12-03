package com.attendance.hr.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.regex.Pattern;

public class AttendanceCorrectionsPanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;

    private JTextField searchField;
    private JComboBox<String> statusFilter;

    private final Color BACKGROUND = new Color(241, 245, 249);
    private final Color BLUE = new Color(37, 99, 235);
    private final Color TEXT = new Color(30, 41, 59);

    public AttendanceCorrectionsPanel() {

        setLayout(new BorderLayout(15, 20));
        setBackground(BACKGROUND);
        setBorder(new EmptyBorder(30, 35, 30, 35));

        add(buildHeader(), BorderLayout.NORTH);
        add(buildMainContent(), BorderLayout.CENTER);
    }

    // =====================================
    // HEADER
    // =====================================

    private JPanel buildHeader() {

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JLabel title = new JLabel("Attendance Corrections");

        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(TEXT);

        JLabel subtitle = new JLabel(
                "Review and manage employee attendance correction requests."
        );

        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(100, 116, 139));

        header.add(title);
        header.add(Box.createVerticalStrut(7));
        header.add(subtitle);

        return header;
    }

    // =====================================
    // MAIN CONTENT
    // =====================================

    private JPanel buildMainContent() {

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setOpaque(false);

        main.add(buildToolbar(), BorderLayout.NORTH);
        main.add(buildTablePanel(), BorderLayout.CENTER);

        return main;
    }

    // =====================================
    // TOOLBAR
    // =====================================

    private JPanel buildToolbar() {

        JPanel toolbar = new JPanel(new BorderLayout());
        toolbar.setBackground(Color.WHITE);

        toolbar.setBorder(
                new EmptyBorder(15, 15, 15, 15)
        );

        searchField = new JTextField();
        searchField.setPreferredSize(new Dimension(220, 38));

        searchField.putClientProperty(
                "JTextField.placeholderText",
                "Search employee..."
        );

        searchField.addActionListener(e -> applyFilters());

        statusFilter = new JComboBox<>(new String[]{
                "All Statuses",
                "Pending",
                "Approved",
                "Rejected"
        });

        statusFilter.setPreferredSize(new Dimension(145, 38));
        statusFilter.addActionListener(e -> applyFilters());

        JButton searchButton = new JButton("Search");
        searchButton.setBackground(BLUE);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);

        searchButton.addActionListener(e -> applyFilters());

        JButton resetButton = new JButton("Reset");
        resetButton.setFocusPainted(false);

        resetButton.addActionListener(e -> {
            searchField.setText("");
            statusFilter.setSelectedIndex(0);
            applyFilters();
        });

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        left.setOpaque(false);

        left.add(new JLabel("Search:"));
        left.add(searchField);
        left.add(searchButton);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        right.setOpaque(false);

        right.add(new JLabel("Status:"));
        right.add(statusFilter);
        right.add(resetButton);

        toolbar.add(left, BorderLayout.WEST);
        toolbar.add(right, BorderLayout.EAST);

        return toolbar;
    }

    // =====================================
    // TABLE
    // =====================================

    private JPanel buildTablePanel() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(226, 232, 240)
                        ),
                        new EmptyBorder(15, 15, 15, 15)
                )
        );

        String[] columns = {
                "Request ID",
                "Employee ID",
                "Employee Name",
                "Date",
                "Original Time",
                "Requested Time",
                "Reason",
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

        table.setRowHeight(42);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));

        table.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 11)
        );

        table.getTableHeader().setBackground(
                new Color(248, 250, 252)
        );

        table.getTableHeader().setForeground(TEXT);
        table.getTableHeader().setPreferredSize(new Dimension(0, 42));

        table.setSelectionBackground(new Color(219, 234, 254));
        table.setSelectionForeground(TEXT);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(226, 232, 240));

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        JPanel actions = buildActions();

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);

        JLabel count = new JLabel(
                "Total Requests: " + model.getRowCount()
        );

        count.setForeground(new Color(100, 116, 139));
        count.setBorder(new EmptyBorder(12, 0, 0, 0));

        bottom.add(count, BorderLayout.WEST);
        bottom.add(actions, BorderLayout.EAST);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    // =====================================
    // DEMO DATA
    // =====================================

    private void addDemoData() {

        model.addRow(new Object[]{
                "REQ-001", "EMP-001", "Ahmed Benali",
                "2026-12-02", "08:30", "08:00",
                "Forgot to check in", "Pending"
        });

        model.addRow(new Object[]{
                "REQ-002", "EMP-002", "Sara Mansouri",
                "2026-12-01", "09:00", "08:00",
                "Device synchronization issue", "Pending"
        });

        model.addRow(new Object[]{
                "REQ-003", "EMP-003", "Mohamed Karim",
                "2026-11-30", "08:15", "08:00",
                "Incorrect attendance time", "Approved"
        });

        model.addRow(new Object[]{
                "REQ-004", "EMP-004", "Amira Haddad",
                "2026-11-29", "09:00", "08:00",
                "Forgot to check in", "Rejected"
        });

        model.addRow(new Object[]{
                "REQ-005", "EMP-005", "Yacine Boudiaf",
                "2026-12-02", "08:20", "08:00",
                "Mobile application issue", "Pending"
        });
    }

    // =====================================
    // ACTION BUTTONS
    // =====================================

    private JPanel buildActions() {

        JPanel actions = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 5)
        );

        actions.setOpaque(false);

        JButton approveButton = new JButton("Approve");
        approveButton.setBackground(new Color(22, 163, 74));
        approveButton.setForeground(Color.WHITE);
        approveButton.setFocusPainted(false);

        JButton rejectButton = new JButton("Reject");
        rejectButton.setBackground(new Color(220, 38, 38));
        rejectButton.setForeground(Color.WHITE);
        rejectButton.setFocusPainted(false);

        approveButton.addActionListener(e -> updateStatus("Approved"));
        rejectButton.addActionListener(e -> updateStatus("Rejected"));

        actions.add(approveButton);
        actions.add(rejectButton);

        return actions;
    }

    // =====================================
    // UPDATE REQUEST STATUS
    // =====================================

    private void updateStatus(String newStatus) {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an attendance correction request first.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int modelRow = table.convertRowIndexToModel(selectedRow);

        String currentStatus = model.getValueAt(modelRow, 7).toString();

        if (!currentStatus.equals("Pending")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Only Pending requests can be reviewed.",
                    "Request Already Reviewed",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to " + newStatus.toLowerCase()
                        + " this request?",
                "Confirm Action",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation == JOptionPane.YES_OPTION) {

            model.setValueAt(newStatus, modelRow, 7);

            JOptionPane.showMessageDialog(
                    this,
                    "Request " + newStatus.toLowerCase() + " successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // =====================================
    // SEARCH AND FILTER
    // =====================================

    private void applyFilters() {

        String search = searchField.getText().trim();
        String status = (String) statusFilter.getSelectedItem();

        RowFilter<DefaultTableModel, Object> searchFilter = null;
        RowFilter<DefaultTableModel, Object> statusRowFilter = null;

        if (!search.isEmpty()) {

            searchFilter = RowFilter.regexFilter(
                    "(?i)" + Pattern.quote(search)
            );
        }

        if (!"All Statuses".equals(status)) {

            statusRowFilter = RowFilter.regexFilter(
                    "^" + Pattern.quote(status) + "$",
                    7
            );
        }

        java.util.List<RowFilter<DefaultTableModel, Object>> filters =
                new java.util.ArrayList<>();

        if (searchFilter != null) {
            filters.add(searchFilter);
        }

        if (statusRowFilter != null) {
            filters.add(statusRowFilter);
        }

        sorter.setRowFilter(
                filters.isEmpty()
                        ? null
                        : RowFilter.andFilter(filters)
        );
    }
}