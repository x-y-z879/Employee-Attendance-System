package com.attendance.hr.theme;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AppTheme {

    // Main Colors
    public static final Color NAVY = new Color(23, 37, 84);
    public static final Color PRIMARY = new Color(37, 99, 235);
    public static final Color PRIMARY_HOVER = new Color(29, 78, 216);

    // Background Colors
    public static final Color BACKGROUND = new Color(241, 245, 249);
    public static final Color WHITE = Color.WHITE;
    public static final Color BORDER = new Color(226, 232, 240);

    // Text Colors
    public static final Color TEXT_PRIMARY = new Color(30, 41, 59);
    public static final Color TEXT_SECONDARY = new Color(100, 116, 139);

    // Status Colors
    public static final Color SUCCESS = new Color(22, 163, 74);
    public static final Color WARNING = new Color(245, 158, 11);
    public static final Color DANGER = new Color(220, 38, 38);

    // Font
    public static final Font FONT =
            new Font("SansSerif", Font.PLAIN, 14);

    public static final Font FONT_BOLD =
            new Font("SansSerif", Font.BOLD, 14);

    public static final Font TITLE_FONT =
            new Font("SansSerif", Font.BOLD, 25);

    // Initialize Theme
    public static void setup() {

        FlatLightLaf.setup();

        UIManager.put("defaultFont", FONT);

        UIManager.put("Panel.background", BACKGROUND);
        UIManager.put("Label.foreground", TEXT_PRIMARY);

        UIManager.put("Button.arc", 10);
        UIManager.put("Component.arc", 10);
        UIManager.put("TextComponent.arc", 8);

        UIManager.put("Component.focusColor", PRIMARY);
        UIManager.put("Component.borderColor", BORDER);

        UIManager.put("Table.rowHeight", 38);
        UIManager.put("Table.showHorizontalLines", true);
        UIManager.put("Table.showVerticalLines", false);

        UIManager.put("Table.selectionBackground",
                new Color(219, 234, 254));

        UIManager.put("Table.selectionForeground", NAVY);

        UIManager.put("ScrollBar.width", 10);

        UIManager.put("Button.margin",
                new Insets(8, 14, 8, 14));
    }

    // Primary Button
    public static JButton createPrimaryButton(String text) {

        JButton button = new JButton(text);

        button.setBackground(PRIMARY);
        button.setForeground(WHITE);
        button.setFont(FONT_BOLD);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // Danger Button
    public static JButton createDangerButton(String text) {

        JButton button = new JButton(text);

        button.setBackground(DANGER);
        button.setForeground(WHITE);
        button.setFont(FONT_BOLD);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // Secondary Button
    public static JButton createSecondaryButton(String text) {

        JButton button = new JButton(text);

        button.setBackground(WHITE);
        button.setForeground(TEXT_PRIMARY);
        button.setFont(FONT_BOLD);
        button.setFocusPainted(false);
        button.setBorder(
                BorderFactory.createLineBorder(BORDER)
        );
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // Page Title
    public static JLabel createPageTitle(String text) {

        JLabel label = new JLabel(text);

        label.setFont(TITLE_FONT);
        label.setForeground(TEXT_PRIMARY);

        return label;
    }

    // Standard Card
    public static JPanel createCard() {

        JPanel panel = new JPanel();

        panel.setBackground(WHITE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(15, 15, 15, 15)
                )
        );

        return panel;
    }
}
