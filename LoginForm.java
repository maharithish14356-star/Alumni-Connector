
package alumniconnect;

import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {

    JTextField txtUsername;
    JPasswordField txtPassword;
    JButton btnLogin;

    public LoginForm() {

        setTitle("Alumni Connect Login");
        setSize(1366,768);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Background Color
        getContentPane().setBackground(new Color(240, 248, 255));

        // Title
        JLabel lblTitle = new JLabel("ALUMNI CONNECT");
        lblTitle.setBounds(220, 30, 300, 40);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(new Color(0, 102, 204));
        add(lblTitle);

        // Login Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(185, 120, 330, 220);
        panel.setBackground(Color.WHITE);

        JLabel lblUser = new JLabel("Username");
        lblUser.setBounds(30, 30, 100, 25);

        txtUsername = new JTextField();
        txtUsername.setBounds(130, 30, 150, 25);

        JLabel lblPass = new JLabel("Password");
        lblPass.setBounds(30, 80, 100, 25);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(130, 80, 150, 25);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(105, 150, 120, 35);

        btnLogin.setBackground(new Color(0, 102, 204));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));

        panel.add(lblUser);
        panel.add(txtUsername);
        panel.add(lblPass);
        panel.add(txtPassword);
        panel.add(btnLogin);

        add(panel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new LoginForm();
    }
}
