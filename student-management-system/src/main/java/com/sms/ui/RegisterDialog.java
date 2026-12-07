package com.sms.ui;

import com.sms.service.UserService;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.sql.SQLException;

public class RegisterDialog extends JDialog {

    private final JTextField usernameField = new JTextField(18);
    private final JTextField emailField = new JTextField(18);
    private final JPasswordField passwordField = new JPasswordField(18);
    private final JPasswordField confirmField = new JPasswordField(18);
    private final UserService userService = new UserService();

    public RegisterDialog(JFrame owner) {
        super(owner, "Register New User", true);

        JPanel form = new JPanel(new GridBagLayout());
        UIUtil.addRow(form, 0, "Username:", usernameField);
        UIUtil.addRow(form, 1, "Email:", emailField);
        UIUtil.addRow(form, 2, "Password:", passwordField);
        UIUtil.addRow(form, 3, "Confirm Password:", confirmField);

        JButton registerBtn = new JButton("Register");
        JButton cancelBtn = new JButton("Cancel");
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        buttons.add(registerBtn);
        buttons.add(cancelBtn);

        registerBtn.addActionListener(e -> doRegister());
        cancelBtn.addActionListener(e -> dispose());

        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
        pack();
        setResizable(false);
        setLocationRelativeTo(owner);
    }

    private void doRegister() {
        try {
            userService.register(usernameField.getText(), emailField.getText(),
                    new String(passwordField.getPassword()),
                    new String(confirmField.getPassword()));
            UIUtil.info(this, "Registration successful! You can now log in.");
            dispose();
        } catch (IllegalArgumentException ex) {
            UIUtil.error(this, ex.getMessage());
        } catch (SQLException ex) {
            UIUtil.error(this, "Database error:\n" + ex.getMessage());
        }
    }
}
