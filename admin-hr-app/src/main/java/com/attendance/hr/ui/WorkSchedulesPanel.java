package com.attendance.hr.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.regex.Pattern;

public class WorkSchedulesPanel extends JPanel {

    private DefaultTableModel model;
    private JTable table;
    private TableRowSorter<DefaultTableModel> sorter;

    private JTextField searchField;
    private JComboBox<String> shiftFilter;

    public WorkSchedulesPanel() {

        setLayout(new BorderLayout(15, 20));
        setBackground(new Color(241, 245, 249));
        setBorder(new EmptyBorder(30, 35, 30, 35));

        add(buildHeader(), BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(0, 15));
        center.setOpaque(false);

        center.add(buildToolbar(), BorderLayout.NORTH);
        center.add(buildTable(), BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);
    }

    // HEADER

    private JPanel buildHeader() {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JLabel title = new JLabel("Work Schedules");

        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(new Color(30, 41, 59));

        JLabel subtitle = new JLabel(
                "Manage employee shifts and working hours."
        );

        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(100, 116, 139));

        panel.add(title);
        panel.add(Box.createVerticalStrut(7));
        panel.add(subtitle);

        return panel;
    }

    // TOOLBAR

    private JPanel buildToolbar() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setOpaque(false);

        JPanel filters = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        filters.setOpaque(false);

        searchField = new JTextField(18);
        searchField.setPreferredSize(new Dimension(200, 36));

        searchField.setToolTipText("Search employee or schedule");

        shiftFilter = new JComboBox<>(
                new String[]{
                        "All Shifts",
                        "Day",
                        "Night"
                }
        );

        shiftFilter.setPreferredSize(new Dimension(130, 36));

        JButton resetButton = new JButton("Reset");

        filters.add(new JLabel("Search:"));
        filters.add(searchField);
        filters.add(new JLabel("Shift:"));
        filters.add(shiftFilter);
        filters.add(resetButton);

        JPanel actions = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );

        actions.setOpaque(false);

        JButton addButton = createButton(
                "+ Add Schedule",
                new Color(37, 99, 235)
        );

        JButton editButton = createButton(
                "Edit",
                new Color(71, 85, 105)
        );

        JButton deleteButton = createButton(
                "Delete",
                new Color(220, 38, 38)
        );

        actions.add(addButton);
        actions.add(editButton);
        actions.add(deleteButton);

        panel.add(filters, BorderLayout.WEST);
        panel.add(actions, BorderLayout.EAST);

        searchField.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

                    public void insertUpdate(
                            javax.swing.event.DocumentEvent e
                    ) {
                        applyFilters();
                    }

                    public void removeUpdate(
                            javax.swing.event.DocumentEvent e
                    ) {
                        applyFilters();
                    }

                    public void changedUpdate(
                            javax.swing.event.DocumentEvent e
                    ) {
                        applyFilters();
                    }
                }
        );

        shiftFilter.addActionListener(e -> applyFilters());

        resetButton.addActionListener(e -> {
            searchField.setText("");
            shiftFilter.setSelectedIndex(0);
            applyFilters();
        });

        addButton.addActionListener(e -> addSchedule());
        editButton.addActionListener(e -> editSchedule());
        deleteButton.addActionListener(e -> deleteSchedule());

        return panel;
    }

    // TABLE

    private JPanel buildTable() {

        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(Color.WHITE);

        container.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(226, 232, 240)
                        ),
                        new EmptyBorder(12, 12, 12, 12)
                )
        );

        String[] columns = {
                "Schedule ID",
                "Employee ID",
                "Employee Name",
                "Department",
                "Shift Type",
                "Start Time",
                "End Time",
                "Working Days"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // DEMO DATA

        model.addRow(new Object[]{
                "SCH-001", "EMP-001", "Ahmed Benali",
                "IT", "Day", "08:00", "16:00",
                "Sunday - Thursday"
        });

        model.addRow(new Object[]{
                "SCH-002", "EMP-002", "Sara Mansouri",
                "HR", "Day", "08:00", "16:00",
                "Sunday - Thursday"
        });

        model.addRow(new Object[]{
                "SCH-003", "EMP-003", "Mohamed Karim",
                "Finance", "Night", "16:00", "08:00",
                "Sunday - Thursday"
        });

        model.addRow(new Object[]{
                "SCH-004", "EMP-004", "Amira Haddad",
                "Sales", "Day", "09:00", "17:00",
                "Sunday - Thursday"
        });

        model.addRow(new Object[]{
                "SCH-005", "EMP-005", "Yacine Boudiaf",
                "IT", "Night", "16:00", "08:00",
                "Sunday - Thursday"
        });

        table = new JTable(model);

        table.setRowHeight(42);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));

        table.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );

        table.getTableHeader().setBackground(
                new Color(248, 250, 252)
        );

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder()
        );

        JLabel countLabel = new JLabel(
                "  Total Schedules: " + model.getRowCount()
        );

        countLabel.setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );

        countLabel.setForeground(
                new Color(71, 85, 105)
        );

        countLabel.setBorder(
                new EmptyBorder(12, 5, 5, 5)
        );

        container.add(scrollPane, BorderLayout.CENTER);
        container.add(countLabel, BorderLayout.SOUTH);

        return container;
    }

    // FILTERS

    private void applyFilters() {

        String search = searchField.getText().trim();

        String selectedShift =
                shiftFilter.getSelectedItem().toString();

        java.util.List<RowFilter<DefaultTableModel, Object>> filters =
                new java.util.ArrayList<>();

        if (!search.isEmpty()) {

            filters.add(
                    RowFilter.regexFilter(
                            "(?i)" + Pattern.quote(search)
                    )
            );
        }

        if (!selectedShift.equals("All Shifts")) {

            filters.add(
                    RowFilter.regexFilter(
                            "^" + Pattern.quote(selectedShift) + "$",
                            4
                    )
            );
        }

        sorter.setRowFilter(
                filters.isEmpty()
                        ? null
                        : RowFilter.andFilter(filters)
        );
    }

    // ADD SCHEDULE

    private void addSchedule() {

        JTextField employeeId = new JTextField();
        JTextField employeeName = new JTextField();
        JTextField department = new JTextField();

        JComboBox<String> shift = new JComboBox<>(
                new String[]{"Day", "Night"}
        );

        JTextField startTime = new JTextField("08:00");
        JTextField endTime = new JTextField("16:00");

        JTextField workingDays = new JTextField(
                "Sunday - Thursday"
        );

        Object[] fields = {
                "Employee ID:", employeeId,
                "Employee Name:", employeeName,
                "Department:", department,
                "Shift Type:", shift,
                "Start Time (HH:mm):", startTime,
                "End Time (HH:mm):", endTime,
                "Working Days:", workingDays
        };

        int result = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Add Work Schedule",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        if (employeeId.getText().trim().isEmpty()
                || employeeName.getText().trim().isEmpty()
                || department.getText().trim().isEmpty()
                || workingDays.getText().trim().isEmpty()) {

            showMessage("Please complete all fields.");
            return;
        }

        if (!isValidTime(startTime.getText())
                || !isValidTime(endTime.getText())) {

            showMessage("Time must use HH:mm format, for example 08:00.");
            return;
        }

        String id = "SCH-" + String.format("%03d", model.getRowCount() + 1);

        model.addRow(new Object[]{
                id,
                employeeId.getText().trim(),
                employeeName.getText().trim(),
                department.getText().trim(),
                shift.getSelectedItem(),
                startTime.getText().trim(),
                endTime.getText().trim(),
                workingDays.getText().trim()
        });
    }

    // EDIT SCHEDULE

    private void editSchedule() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            showMessage("Please select a schedule first.");
            return;
        }

        int row = table.convertRowIndexToModel(selectedRow);

        JTextField employeeName = new JTextField(
                model.getValueAt(row, 2).toString()
        );

        JTextField department = new JTextField(
                model.getValueAt(row, 3).toString()
        );

        JComboBox<String> shift = new JComboBox<>(
                new String[]{"Day", "Night"}
        );

        shift.setSelectedItem(model.getValueAt(row, 4).toString());

        JTextField startTime = new JTextField(
                model.getValueAt(row, 5).toString()
        );

        JTextField endTime = new JTextField(
                model.getValueAt(row, 6).toString()
        );

        JTextField workingDays = new JTextField(
                model.getValueAt(row, 7).toString()
        );

        Object[] fields = {
                "Employee Name:", employeeName,
                "Department:", department,
                "Shift Type:", shift,
                "Start Time:", startTime,
                "End Time:", endTime,
                "Working Days:", workingDays
        };

        int result = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Edit Work Schedule",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        if (employeeName.getText().trim().isEmpty()
                || department.getText().trim().isEmpty()
                || workingDays.getText().trim().isEmpty()) {

            showMessage("Please complete all fields.");
            return;
        }

        if (!isValidTime(startTime.getText())
                || !isValidTime(endTime.getText())) {

            showMessage("Please enter valid times using HH:mm.");
            return;
        }

        model.setValueAt(employeeName.getText().trim(), row, 2);
        model.setValueAt(department.getText().trim(), row, 3);
        model.setValueAt(shift.getSelectedItem(), row, 4);
        model.setValueAt(startTime.getText().trim(), row, 5);
        model.setValueAt(endTime.getText().trim(), row, 6);
        model.setValueAt(workingDays.getText().trim(), row, 7);
    }

    // DELETE SCHEDULE

    private void deleteSchedule() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            showMessage("Please select a schedule first.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this schedule?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {

            int row = table.convertRowIndexToModel(selectedRow);

            model.removeRow(row);
        }
    }

    // HELPERS

    private boolean isValidTime(String time) {

        if (time == null || !time.matches("\\d{2}:\\d{2}")) {
            return false;
        }

        try {
            java.time.LocalTime.parse(time);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setBackground(color);
        button.setForeground(Color.WHITE);

        button.setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );

        button.setFocusPainted(false);
        button.setBorder(
                new EmptyBorder(9, 14, 9, 14)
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
                "Work Schedules",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}