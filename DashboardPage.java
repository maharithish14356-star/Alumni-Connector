package alumniconnect;

import javax.swing.*;
import java.sql.*;

public class DashboardPage extends JFrame {

    public DashboardPage() {
    	UITheme.applyTheme(this);
    	

        setTitle("Dashboard");
        setSize(400,300);
        setLayout(null);

        JLabel lblAlumni = new JLabel();
        lblAlumni.setBounds(50,50,300,30);
        add(lblAlumni);

        JLabel lblJobs = new JLabel();
        lblJobs.setBounds(50,100,300,30);
        add(lblJobs);

        JLabel lblApplications = new JLabel();
        lblApplications.setBounds(50,150,300,30);
        add(lblApplications);

        try {

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/alumniconnect",
                    "root",
                    "root");

            Statement st = con.createStatement();

            ResultSet rs1 = st.executeQuery("SELECT COUNT(*) FROM users");
            if(rs1.next()) {
                lblAlumni.setText("Total Alumni : " + rs1.getInt(1));
            }

            ResultSet rs2 = st.executeQuery("SELECT COUNT(*) FROM jobs");
            if(rs2.next()) {
                lblJobs.setText("Total Jobs : " + rs2.getInt(1));
            }

            ResultSet rs3 = st.executeQuery("SELECT COUNT(*) FROM applications");
            if(rs3.next()) {
                lblApplications.setText("Total Applications : " + rs3.getInt(1));
            }

            con.close();

        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }

        setVisible(true);
    }

    public static void main(String[] args) {
        new DashboardPage();
    }
}