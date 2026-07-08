package alumniconnect;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewMessagesPage extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewMessagesPage() {
    	UITheme.applyTheme(this);

        setTitle("View Messages");
        setSize(700,400);
        setLayout(null);

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Message ID");
        model.addColumn("Sender");
        model.addColumn("Receiver");
        model.addColumn("Message");

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20,20,650,300);
        add(sp);

        try {

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/alumniconnect",
                "root",
                "root"
            );

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM messages"
            );

            while(rs.next()) {

                model.addRow(new Object[] {
                    rs.getInt("message_id"),
                    rs.getString("sender_email"),
                    rs.getString("receiver_email"),
                    rs.getString("message_text")
                });
            }

            con.close();

        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }

        setVisible(true);
    }

    public static void main(String[] args) {
        new ViewMessagesPage();
    }
}
