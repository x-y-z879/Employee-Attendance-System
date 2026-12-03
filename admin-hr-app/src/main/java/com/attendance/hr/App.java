package com.attendance.hr;

import com.attendance.hr.ui.DashboardPanel;
import com.attendance.hr.ui.LoginPanel;
import com.attendance.hr.theme.AppTheme;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class App {

    private static JFrame frame;

    public static void main(String[] args) {

        AppTheme.setup();

        SwingUtilities.invokeLater(() -> {

            frame = new JFrame("HR Admin - Employee Attendance System");

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            frame.setSize(1350, 800);

            frame.setMinimumSize(
                    new java.awt.Dimension(1100, 700)
            );

            frame.setLocationRelativeTo(null);

            showLogin();

            frame.setVisible(true);
        });
    }

    public static void showLogin() {

        frame.setContentPane(
                new LoginPanel(App::showDashboard)
        );

        frame.revalidate();
        frame.repaint();
    }

    public static void showDashboard() {

        frame.setContentPane(
                new DashboardPanel(App::showLogin)
        );

        frame.revalidate();
        frame.repaint();
    }
}
