package alumniconnect;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewEventsPage extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewEventsPage() {
    	UITheme.applyTheme(this);

        setTitle("View Events");
        setSize(600, 400);
        setLayout(null);

        model = new DefaultTableModel();
        model.addColumn("Event ID");
        model.addColumn("Event Name");
        model.addColumn("Event Date");
        model.addColumn("Location");

        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 20, 550, 300);
        add(sp);

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/alumniconnect",
                    "root",
                    "root");

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM events");

            while(rs.next()) {

                model.addRow(new Object[] {
                        rs.getInt("event_id"),
                        rs.getString("event_name"),
                        rs.getString("event_date"),
                        rs.getString("location")
                });
            }

            con.close();

        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }

        setVisible(true);
    }

    public static void main(String[] args) {
        new ViewEventsPage();
    }
}
