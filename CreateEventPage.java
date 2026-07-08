package alumniconnect;

import javax.swing.*;
import java.sql.*;

public class CreateEventPage extends JFrame {

    JTextField txtName, txtDate, txtLocation;

    public CreateEventPage() {
    	UITheme.applyTheme(this);

        setTitle("Create Event");
        setSize(400,300);
        setLayout(null);

        JLabel lblName = new JLabel("Event Name");
        lblName.setBounds(50,50,100,30);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(170,50,150,30);
        add(txtName);

        JLabel lblDate = new JLabel("Event Date");
        lblDate.setBounds(50,100,100,30);
        add(lblDate);

        txtDate = new JTextField();
        txtDate.setBounds(170,100,150,30);
        add(txtDate);

        JLabel lblLocation = new JLabel("Location");
        lblLocation.setBounds(50,150,100,30);
        add(lblLocation);

        txtLocation = new JTextField();
        txtLocation.setBounds(170,150,150,30);
        add(txtLocation);

        JButton btnCreate = new JButton("Create Event");
        btnCreate.setBounds(120,210,150,30);
        add(btnCreate);

        btnCreate.addActionListener(e -> {

            try {

                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/alumniconnect",
                        "root",
                        "root");

                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO events(event_name,event_date,location) VALUES(?,?,?)");

                ps.setString(1, txtName.getText());
                ps.setString(2, txtDate.getText());
                ps.setString(3, txtLocation.getText());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        "Event created successfully!");

                con.close();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        ex.getMessage());
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new CreateEventPage();
    }
}