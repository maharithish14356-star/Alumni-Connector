package alumniconnect;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewAppliedJobsPage extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewAppliedJobsPage() {
    	UITheme.applyTheme(this);

        setTitle("Applied Jobs");
        setSize(600, 400);
        setLayout(null);

        model = new DefaultTableModel();

        model.addColumn("Application ID");
        model.addColumn("Job ID");
        model.addColumn("Company");
        model.addColumn("Role");

        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 20, 540, 300);
        add(sp);

        try {

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/alumniconnect",
                    "root",
                    "root");

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM applications");

            while (rs.next()) {

                model.addRow(new Object[] {
                        rs.getInt("application_id"),
                        rs.getInt("job_id"),
                        rs.getString("company"),
                        rs.getString("role")
                });
            }

            con.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }

        setVisible(true);
    }

    public static void main(String[] args) {
        new ViewAppliedJobsPage();
    }
}