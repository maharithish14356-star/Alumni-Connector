
	package alumniconnect;

	import javax.swing.*;
	import javax.swing.table.DefaultTableModel;
	import java.sql.*;

	public class ViewJobsPage extends JFrame {

	    JTable table;
	    DefaultTableModel model;

	    public ViewJobsPage() {
	    	UITheme.applyTheme(this);

	        setTitle("View Jobs");
	        setSize(600, 400);
	        setLayout(null);

	        model = new DefaultTableModel();
	        model.addColumn("Job ID");
	        model.addColumn("Company");
	        model.addColumn("Role");
	        model.addColumn("Location");

	        table = new JTable(model);

	        JScrollPane sp = new JScrollPane(table);
	        sp.setBounds(20, 20, 540, 300);
	        add(sp);
	        JButton btnDelete = new JButton("Delete Job");
	        btnDelete.setBounds(220, 330, 150, 30);
	        add(btnDelete);
	        JButton btnUpdate = new JButton("Update Job");
	        btnUpdate.setBounds(50, 330, 150, 30);
	        add(btnUpdate);
	        JButton btnApply = new JButton("Apply Job");
	        btnApply.setBounds(390, 330, 150, 30);
	        add(btnApply);
	        btnApply.addActionListener(e -> {

	            int selectedRow = table.getSelectedRow();

	            if (selectedRow == -1) {
	                JOptionPane.showMessageDialog(this,
	                        "Please select a job.");
	                return;
	            }

	            int jobId = Integer.parseInt(
	                    model.getValueAt(selectedRow, 0).toString());

	            String company =
	                    model.getValueAt(selectedRow, 1).toString();

	            String role =
	                    model.getValueAt(selectedRow, 2).toString();

	            try {

	                Connection con = DriverManager.getConnection(
	                        "jdbc:mysql://localhost:3306/alumniconnect",
	                        "root",
	                        "root");

	                PreparedStatement ps = con.prepareStatement(
	                        "INSERT INTO applications(job_id, company, role) VALUES (?, ?, ?)");

	                ps.setInt(1, jobId);
	                ps.setString(2, company);
	                ps.setString(3, role);

	                ps.executeUpdate();

	                JOptionPane.showMessageDialog(this,
	                        "Job applied successfully!");

	                con.close();

	            } catch (Exception ex) {
	                JOptionPane.showMessageDialog(this,
	                        ex.getMessage());
	            }

	        });
	        btnUpdate.addActionListener(e -> {

	            int selectedRow = table.getSelectedRow();

	            if (selectedRow == -1) {
	                JOptionPane.showMessageDialog(this,
	                        "Please select a job.");
	                return;
	            }

	            String company = JOptionPane.showInputDialog(
	                    this,
	                    "Enter Company:",
	                    model.getValueAt(selectedRow, 1));

	            String role = JOptionPane.showInputDialog(
	                    this,
	                    "Enter Role:",
	                    model.getValueAt(selectedRow, 2));

	            String location = JOptionPane.showInputDialog(
	                    this,
	                    "Enter Location:",
	                    model.getValueAt(selectedRow, 3));
	            
	            int jobId = Integer.parseInt(
	                    model.getValueAt(selectedRow, 0).toString());

	            try {
	                Connection con = DriverManager.getConnection(
	                        "jdbc:mysql://localhost:3306/alumniconnect",
	                        "root",
	                        "root");

	                PreparedStatement ps = con.prepareStatement(
	                        "UPDATE jobs SET company=?, role=?, location=? WHERE job_id=?");

	                ps.setString(1, company);
	                ps.setString(2, role);
	                ps.setString(3, location);
	                ps.setInt(4, jobId);

	                ps.executeUpdate();

	                JOptionPane.showMessageDialog(this,
	                        "Job updated successfully!");

	                con.close();

	            } catch (Exception ex) {
	                JOptionPane.showMessageDialog(this,
	                        ex.getMessage());
	            }

	            });
	            

	        
	       
	        btnDelete.addActionListener(e -> {
	        

	        	    

	            int selectedRow = table.getSelectedRow();

	            if (selectedRow == -1) {
	                JOptionPane.showMessageDialog(this, "Please select a job.");
	                return;
	            }

	            int jobId = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());

	            try {
	                Connection con = DriverManager.getConnection(
	                        "jdbc:mysql://localhost:3306/alumniconnect",
	                        "root",
	                        "root");

	                PreparedStatement ps =
	                        con.prepareStatement("DELETE FROM jobs WHERE job_id=?");

	                ps.setInt(1, jobId);

	                ps.executeUpdate();

	                model.removeRow(selectedRow);

	                JOptionPane.showMessageDialog(this,
	                        "Job deleted successfully!");

	                con.close();

	            } catch (Exception ex) {
	                JOptionPane.showMessageDialog(this, ex.getMessage());
	            }
	        });

	        try {
	            Connection con = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/alumniconnect",
	                    "root",
	                    "root"); // change password if needed

	            Statement st = con.createStatement();

	            ResultSet rs = st.executeQuery("SELECT * FROM jobs");

	            while (rs.next()) {

	                model.addRow(new Object[] {
	                        rs.getInt("job_id"),
	                        rs.getString("company"),
	                        rs.getString("role"),
	                        rs.getString("location")
	                });
	            }

	            con.close();

	        } catch (Exception e) {
	            JOptionPane.showMessageDialog(this, e.getMessage());
	        }

	        setVisible(true);
	    }

	    public static void main(String[] args) {
	        new ViewJobsPage();
	    }
	}


