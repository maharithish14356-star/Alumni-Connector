
	package alumniconnect;

	import javax.swing.*;
	import java.sql.*;

	public class EditProfilePage extends JFrame {

	    JTextField txtName, txtEmail;
	    JButton btnUpdate;

	    public EditProfilePage() {
	    	UITheme.applyTheme(this);

	        setTitle("Edit Profile");
	        setSize(400, 250);
	        setLayout(null);

	        JLabel lblName = new JLabel("Name:");
	        lblName.setBounds(50, 50, 100, 30);
	        add(lblName);

	        txtName = new JTextField();
	        txtName.setBounds(150, 50, 180, 30);
	        add(txtName);

	        JLabel lblEmail = new JLabel("Email:");
	        lblEmail.setBounds(50, 100, 100, 30);
	        add(lblEmail);

	        txtEmail = new JTextField();
	        txtEmail.setBounds(150, 100, 180, 30);
	        add(txtEmail);

	        btnUpdate = new JButton("Update");
	        btnUpdate.setBounds(150, 150, 100, 30);
	        add(btnUpdate);

	        loadUserData();

	        btnUpdate.addActionListener(e -> updateProfile());

	        setVisible(true);
	    }

	    private void loadUserData() {
	        try {
	            Connection con = DBTest.getConnection();

	            String sql = "SELECT * FROM users WHERE email=?";
	            PreparedStatement ps = con.prepareStatement(sql);
	            
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                txtName.setText(rs.getString("name"));
	                txtEmail.setText(rs.getString("email"));
	            }

	            rs.close();
	            ps.close();
	            con.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    private void updateProfile() {
	        try {
	            Connection con = DBTest.getConnection();

	            String sql =
	                "UPDATE users SET name=?, email=? WHERE email=?";

	            PreparedStatement ps = con.prepareStatement(sql);

	            ps.setString(1, txtName.getText());
	            ps.setString(2, txtEmail.getText());
	           
	            int result = ps.executeUpdate();

	            if (result > 0) {
	               
	                JOptionPane.showMessageDialog(this,
	                        "Profile Updated Successfully");
	            }

	            ps.close();
	            con.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}
	


