package com.sms.ui;

import com.sms.model.User;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Font;

public class DashboardFrame extends JFrame {

    private static final String CARD_STUDENTS = "students";
    private static final String CARD_SEARCH = "search";

    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final StudentPanel studentPanel = new StudentPanel();
    private final SearchPanel searchPanel = new SearchPanel();

    public DashboardFrame(User user) {
        super("Student Management System - Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(950, 600);
        setLocationRelativeTo(null);

        JLabel welcome = new JLabel("Logged in as: " + user.getUsername()
                + "  (" + user.getEmail() + ")");
        welcome.setFont(welcome.getFont().deriveFont(Font.BOLD, 14f));
        welcome.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        content.add(studentPanel, CARD_STUDENTS);
        content.add(searchPanel, CARD_SEARCH);

        add(welcome, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
        setJMenuBar(buildMenuBar());

        studentPanel.reload();
    }

    private JMenuBar buildMenuBar() {
        JMenuBar bar = new JMenuBar();

        JMenu file = new JMenu("File");
        JMenuItem logout = new JMenuItem("Logout");
        JMenuItem exit = new JMenuItem("Exit");
        logout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
        exit.addActionListener(e -> System.exit(0));
        file.add(logout);
        file.addSeparator();
        file.add(exit);

        JMenu student = new JMenu("Student");
        JMenuItem add = new JMenuItem("Add Student");
        JMenuItem manage = new JMenuItem("View / Manage Students");
        add.addActionListener(e -> {
            cards.show(content, CARD_STUDENTS);
            studentPanel.reload();
            studentPanel.focusForNewStudent();
        });
        manage.addActionListener(e -> {
            cards.show(content, CARD_STUDENTS);
            studentPanel.reload();
        });
        student.add(add);
        student.add(manage);

        JMenu search = new JMenu("Search");
        JMenuItem searchItem = new JMenuItem("Search Student");
        searchItem.addActionListener(e -> cards.show(content, CARD_SEARCH));
        search.add(searchItem);

        JMenu help = new JMenu("Help");
        JMenuItem about = new JMenuItem("About Application");
        about.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Student Management System v1.0\n"
                        + "Java Swing + JDBC + MySQL\n\n"
                        + "Features: Register/Login, Student CRUD, Search.",
                "About", JOptionPane.INFORMATION_MESSAGE));
        help.add(about);

        bar.add(file);
        bar.add(student);
        bar.add(search);
        bar.add(help);
        return bar;
    }
}
