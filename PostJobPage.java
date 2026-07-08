package alumniconnect;

import javax.swing.*;
import java.sql.*;

public class PostJobPage extends JFrame {

    JTextField txtCompany, txtRole, txtLocation;

    public PostJobPage() {
    	UITheme.applyTheme(this);

        setTitle("Post Job");
        setSize(400,500);
        setLayout(null);

        JLabel lblCompany = new JLabel("Company:");
        lblCompany.setBounds(50,50,100,25);
        add(lblCompany);

        txtCompany = new JTextField();
        txtCompany.setBounds(150,50,150,25);
        add(txtCompany);

        JLabel lblRole = new JLabel("Role:");
        lblRole.setBounds(50,100,100,25);
        add(lblRole);

        txtRole = new JTextField();
        txtRole.setBounds(150,100,150,25);
        add(txtRole);
 
        

        JLabel lblLocation = new JLabel("Location:");
        lblLocation.setBounds(50,150,100,25);
        add(lblLocation);

        txtLocation = new JTextField();
        txtLocation.setBounds(150,150,150,25);
        add(txtLocation);

        JButton btnPost = new JButton("Post Job");
        btnPost.setBounds(120,200,120,30);
        add(btnPost);

        btnPost.addActionListener(e -> postJob());

        setVisible(true);
    }

    private void postJob() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/alumniconnect",
                "root",
                "root"
            );

            String sql =
                "INSERT INTO jobs(company, role, location) VALUES (?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, txtCompany.getText());
            pst.setString(2, txtRole.getText());
            pst.setString(3, txtLocation.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Job Posted Successfully!");

            con.close();

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new PostJobPage();
    }
}


