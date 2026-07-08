
	package alumniconnect;

	import javax.swing.*;
	import java.sql.Connection;
	import java.sql.PreparedStatement;

	public class ChangePasswordPage extends JFrame {

	    JTextField txtEmail;
	    JPasswordField txtPassword;
	    JButton btnChange;

	    public ChangePasswordPage() {
	    	UITheme.applyTheme(this);

	        setTitle("Change Password");
	        setSize(400, 250);
	        setLayout(null);

	        JLabel lblEmail = new JLabel("Email:");
	        lblEmail.setBounds(50, 50, 100, 30);
	        add(lblEmail);

	        txtEmail = new JTextField();
	        txtEmail.setBounds(150, 50, 180, 30);
	       
	        add(txtEmail);

	        JLabel lblPassword = new JLabel("New Password:");
	        lblPassword.setBounds(50, 100, 100, 30);
	        add(lblPassword);

	        txtPassword = new JPasswordField();
	        txtPassword.setBounds(150, 100, 180, 30);
	        add(txtPassword);

	        btnChange = new JButton("Change");
	        btnChange.setBounds(150, 150, 100, 30);
	        add(btnChange);

	        btnChange.addActionListener(e -> changePassword());

	        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	        setVisible(true);
	    }

	    private void changePassword() {
	        try {
	            Connection con = DBTest.getConnection();

	            String sql =
	                "UPDATE users SET password=? WHERE email=?";

	            PreparedStatement ps = con.prepareStatement(sql);

	            ps.setString(1, new String(txtPassword.getPassword()));
	            ps.setString(2, txtEmail.getText());

	            int result = ps.executeUpdate();

	            if(result > 0) {
	                JOptionPane.showMessageDialog(this,
	                        "Password Changed Successfully");
	            }

	            ps.close();
	            con.close();

	        } catch(Exception e) {
	            e.printStackTrace();
	        }
	    }
	}


