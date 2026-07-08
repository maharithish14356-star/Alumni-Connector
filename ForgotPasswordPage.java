package alumniconnect;

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class ForgotPasswordPage extends JFrame {

    JTextField txtEmail, txtAnswer;
    JButton btnCheck;

    public ForgotPasswordPage() {
    	UITheme.applyTheme(this);

        setTitle("Forgot Password");
        setSize(400,300);
        setLayout(null);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(50,50,100,30);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(170,50,150,30);
        add(txtEmail);

        JLabel lblAnswer = new JLabel("Security Answer");
        lblAnswer.setBounds(50,100,120,30);
        add(lblAnswer);

        txtAnswer = new JTextField();
        txtAnswer.setBounds(170,100,150,30);
        add(txtAnswer);

        btnCheck = new JButton("Get Password");
        btnCheck.setBounds(120,170,150,30);
        add(btnCheck);

        btnCheck.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                try {

                    Connection con = DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/alumniconnect",
                            "root",
                            "root");

                    PreparedStatement ps = con.prepareStatement(
                            "SELECT password FROM users WHERE email=? AND security_answer=?");

                    ps.setString(1, txtEmail.getText());
                    ps.setString(2, txtAnswer.getText());

                    ResultSet rs = ps.executeQuery();

                    if(rs.next()) {
                        JOptionPane.showMessageDialog(null,
                                "Your Password is: " + rs.getString("password"));
                    }
                    else {
                        JOptionPane.showMessageDialog(null,
                                "Invalid Details");
                    }

                    con.close();

                } catch(Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new ForgotPasswordPage();
    }
}
