
	package alumniconnect;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewAllAlumniPage extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewAllAlumniPage() {
    	UITheme.applyTheme(this);

        setTitle("All Alumni");
        setSize(600, 400);
        setLayout(null);

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Email");

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 20, 540, 300);
        add(scrollPane);

        loadAlumni();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    private void loadAlumni() {

        try {
            Connection con = DBTest.getConnection();

            String sql =
                "SELECT user_id, name, email FROM users";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("user_id"),
                    rs.getString("name"),
                    rs.getString("email")
                });
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new ViewAllAlumniPage();
    }
}
	


