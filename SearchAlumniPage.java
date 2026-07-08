
	package alumniconnect;

	import javax.swing.*;
	import javax.swing.table.DefaultTableModel;
	import java.sql.*;

	public class SearchAlumniPage extends JFrame {

	    JTextField txtSearch;
	    JButton btnSearch;
	    JTable table;
	    DefaultTableModel model;

	    public SearchAlumniPage() {
	    	UITheme.applyTheme(this);

	        setTitle("Search Alumni");
	        setSize(600, 400);
	        setLayout(null);

	        JLabel lblSearch = new JLabel("Name:");
	        lblSearch.setBounds(20, 20, 50, 30);
	        add(lblSearch);

	        txtSearch = new JTextField();
	        txtSearch.setBounds(80, 20, 200, 30);
	        add(txtSearch);

	        btnSearch = new JButton("Search");
	        btnSearch.setBounds(300, 20, 100, 30);
	        add(btnSearch);

	        model = new DefaultTableModel();
	        model.addColumn("ID");
	        model.addColumn("Name");
	        model.addColumn("Email");

	        table = new JTable(model);

	        JScrollPane scrollPane = new JScrollPane(table);
	        scrollPane.setBounds(20, 70, 540, 250);
	        add(scrollPane);

	        btnSearch.addActionListener(e -> searchAlumni());

	        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	        setVisible(true);
	    }

	    private void searchAlumni() {
	        try {
	            model.setRowCount(0);

	            Connection con = DBTest.getConnection();

	            String sql =
	            		"SELECT user_id, name, email FROM users WHERE name LIKE ?";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setString(1, "%" + txtSearch.getText() + "%");

	            ResultSet rs = ps.executeQuery();

	            while(rs.next()) {
	                model.addRow(new Object[]{
	                	rs.getInt("user_id"),
	                    rs.getString("name"),
	                    rs.getString("email")
	                });
	            }

	            rs.close();
	            ps.close();
	            con.close();

	        } catch(Exception e) {
	            e.printStackTrace();
	        }
	    }
	}


