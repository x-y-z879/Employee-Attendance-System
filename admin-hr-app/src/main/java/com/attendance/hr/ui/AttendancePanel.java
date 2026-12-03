package com.attendance.hr.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.regex.Pattern;

public class AttendancePanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;

    private JTextField searchField;
    private JComboBox<String> statusFilter;

    private final Color BACKGROUND = new Color(241, 245, 249);
    private final Color BLUE = new Color(37, 99, 235);
    private final Color TEXT = new Color(30, 41, 59);

    public AttendancePanel() {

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

        JLabel title = new JLabel("Attendance Records");
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(TEXT);

        JLabel subtitle = new JLabel(
                "View and manage employee attendance records."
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
    // SEARCH AND FILTERS
    // =====================================

    private JPanel buildToolbar() {

        JPanel toolbar = new JPanel(new BorderLayout(10, 0));
        toolbar.setBackground(Color.WHITE);

        toolbar.setBorder(
                new EmptyBorder(15, 15, 15, 15)
        );

        searchField = new JTextField();
        searchField.setPreferredSize(new Dimension(250, 38));

        searchField.putClientProperty(
                "JTextField.placeholderText",
                "Search employee..."
        );

        searchField.addActionListener(e -> applyFilters());

        statusFilter = new JComboBox<>(new String[]{
                "All Statuses",
                "Present",
                "Late",
                "Absent",
                "Incomplete"
        });

        statusFilter.setPreferredSize(new Dimension(150, 38));

        statusFilter.addActionListener(e -> applyFilters());

        JButton searchButton = new JButton("Search");
        searchButton.setBackground(BLUE);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        searchButton.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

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

        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setForeground(TEXT);

        left.add(searchLabel);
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
    // ATTENDANCE TABLE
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

        table.setRowHeight(42);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));

        table.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );

        table.getTableHeader().setBackground(
                new Color(248, 250, 252)
        );

        table.getTableHeader().setForeground(TEXT);
        table.getTableHeader().setPreferredSize(new Dimension(0, 42));

        table.setSelectionBackground(
                new Color(219, 234, 254)
        );

        table.setSelectionForeground(TEXT);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(226, 232, 240));

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        JLabel recordCount = new JLabel(
                "Total Records: " + model.getRowCount()
        );

        recordCount.setForeground(
                new Color(100, 116, 139)
        );

        recordCount.setBorder(
                new EmptyBorder(12, 0, 0, 0)
        );

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(recordCount, BorderLayout.SOUTH);

        return panel;
    }

    // =====================================
    // DEMO DATA
    // =====================================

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
                "2026-12-03", "--:--", "--:--", "Absent"
        });

        model.addRow(new Object[]{
                "EMP-004", "Amira Haddad", "Sales",
                "2026-12-03", "08:05", "12:00", "Incomplete"
        });

        model.addRow(new Object[]{
                "EMP-005", "Yacine Boudiaf", "IT",
                "2026-12-03", "07:55", "16:05", "Present"
        });

        model.addRow(new Object[]{
                "EMP-006", "Lina Saidi", "HR",
                "2026-12-03", "08:10", "16:00", "Present"
        });

        model.addRow(new Object[]{
                "EMP-007", "Omar Belkacem", "Finance",
                "2026-12-03", "08:40", "16:00", "Late"
        });
    }

    // =====================================
    // SEARCH AND FILTER LOGIC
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
                    6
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