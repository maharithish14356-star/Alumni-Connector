
	package alumniconnect;

	import javax.swing.*;
	import java.io.File;
	import java.awt.Image;

	public class ProfilePage extends JFrame {
		

		    private JLabel photoLabel;
		    private String photoPath = "";

		  
	
	    public ProfilePage() {
	    	UITheme.applyTheme(this);

	        setTitle("My Profile");
	        setSize(500,450);
	        setLayout(null);
	        photoLabel = new JLabel("No Photo");
	        photoLabel.setBounds(220, 50, 150, 150);
	        add(photoLabel);

	        JButton btnUpload = new JButton("Upload Photo");
	        btnUpload.setBounds(220, 220, 150, 30);
	        add(btnUpload);

	        btnUpload.addActionListener(e -> {
	            JFileChooser chooser = new JFileChooser();

	            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
	                File file = chooser.getSelectedFile();
	                photoPath = file.getAbsolutePath();

	                ImageIcon icon = new ImageIcon(photoPath);
	                Image img = icon.getImage().getScaledInstance(
	                        150, 150, Image.SCALE_SMOOTH);

	                photoLabel.setIcon(new ImageIcon(img));
	                photoLabel.setText("");
	            }
	        });
	        JButton btnEdit = new JButton("Edit Profile");
	        btnEdit.setBounds(50, 150, 150, 30);
	        add(btnEdit);

	        btnEdit.addActionListener(e -> {
	            new EditProfilePage();
	        });

	        JButton btnLogout = new JButton("Logout");
	        btnLogout.setBounds(50, 200, 100, 30);
	        add(btnLogout);

	        btnLogout.addActionListener(e -> {
	            dispose();
	            new LoginForm();
	        });
	        JButton btnChangePassword = new JButton("Change Password");
	        btnChangePassword.setBounds(50, 200, 150, 30);
	        add(btnChangePassword);

	        btnChangePassword.addActionListener(e -> {
	            new ChangePasswordPage();
	        });
	        JButton btnSearch = new JButton("Search Alumni");
	        btnSearch.setBounds(50, 300, 150, 30);
	        add(btnSearch);

	        btnSearch.addActionListener(e -> {
	            new SearchAlumniPage();
	        });

	        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	        setVisible(true);
	    }
	}
	


