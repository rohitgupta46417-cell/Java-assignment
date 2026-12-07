package com.sms.ui;

import com.sms.model.User;
import com.sms.service.UserService;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.sql.SQLException;

public class LoginFrame extends JFrame {

    private final JTextField usernameField = new JTextField(18);
    private final JPasswordField passwordField = new JPasswordField(18);
    private final UserService userService = new UserService();

    public LoginFrame() {
        super("Student Management System - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel title = new JLabel("Student Management System", JLabel.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        title.setBorder(BorderFactory.createEmptyBorder(16, 10, 6, 10));

        JPanel form = new JPanel(new GridBagLayout());
        UIUtil.addRow(form, 0, "Username:", usernameField);
        UIUtil.addRow(form, 1, "Password:", passwordField);

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        buttons.add(loginBtn);
        buttons.add(registerBtn);

        loginBtn.addActionListener(e -> doLogin());
        registerBtn.addActionListener(e -> new RegisterDialog(this).setVisible(true));
        getRootPane().setDefaultButton(loginBtn);

        add(title, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private void doLogin() {
        try {
            User user = userService.login(usernameField.getText(),
                    new String(passwordField.getPassword()));
            if (user == null) {
                UIUtil.error(this, "Invalid username or password.");
                passwordField.setText("");
                return;
            }
            new DashboardFrame(user).setVisible(true);
            dispose();
        } catch (IllegalArgumentException ex) {
            UIUtil.error(this, ex.getMessage());
        } catch (SQLException ex) {
            UIUtil.error(this, "Database error:\n" + ex.getMessage());
        }
    }
}
