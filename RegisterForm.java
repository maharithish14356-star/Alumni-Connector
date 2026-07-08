
	package alumniconnect;

	import javax.swing.*;
	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.PreparedStatement;
	import javax.swing.JOptionPane;

	public class RegisterForm extends JFrame {

	    JTextField txtName;
	    JTextField txtEmail;
	    JPasswordField txtPassword;
	    JButton btnRegister;

	    public RegisterForm() {
	    	UITheme.applyTheme(this);

	        setTitle("Register");
	        setSize(300, 250);
	        setLayout(null);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	        JLabel lblName = new JLabel("Name");
	        lblName.setBounds(20, 20, 80, 25);
	        add(lblName);

	        txtName = new JTextField();
	        txtName.setBounds(100, 20, 150, 25);
	        add(txtName);

	        JLabel lblEmail = new JLabel("Email");
	        lblEmail.setBounds(20, 60, 80, 25);
	        add(lblEmail);

	        txtEmail = new JTextField();
	        txtEmail.setBounds(100, 60, 150, 25);
	        add(txtEmail);

	        JLabel lblPassword = new JLabel("Password");
	        lblPassword.setBounds(20, 100, 80, 25);
	        add(lblPassword);

	        txtPassword = new JPasswordField();
	        txtPassword.setBounds(100, 100, 150, 25);
	        add(txtPassword);

	        btnRegister = new JButton("Register");
	        btnRegister.setBounds(100, 150, 100, 30);
	        add(btnRegister);
	        btnRegister.addActionListener(e -> registerUser());

	        setVisible(true);
	    }
	    private void registerUser() {

	        String name = txtName.getText();
	        String email = txtEmail.getText();
	        String password = String.valueOf(txtPassword.getPassword());

	        try {
	        	Connection con = DriverManager.getConnection(
	        		    "jdbc:mysql://localhost:3306/alumniconnect",
	        		    "root",
	        		    "root"
	        		);
	        	PreparedStatement ps = con.prepareStatement(
	        		    "INSERT INTO users(name,email,password) VALUES(?,?,?)"
	        		);
	        	ps.setString(1, name);
	        	ps.setString(2, email);
	        	ps.setString(3, password);
	        	ps.executeUpdate();
	        	JOptionPane.showMessageDialog(this, "Registration Successful");
	        	ps.close();
	        	con.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    public static void main(String[] args) {
	        new RegisterForm();
	    }
	}
	


