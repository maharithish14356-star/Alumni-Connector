
	package alumniconnect;

	import javax.swing.*;

	public class homepage extends JFrame {

	    public homepage() {
	    	UITheme.applyTheme(this);

	        setTitle("Alumni Home");
	        setSize(400, 900);
	        setLayout(null);

	        JLabel lbl = new JLabel("Welcome to Alumni Portal");
	        lbl.setBounds(100, 100, 200, 30);
	        add(lbl);
	        
	        JButton btnProfile = new JButton("View Profile");
	        btnProfile.setBounds(120, 150, 150, 30);
	        add(btnProfile);
	        btnProfile.addActionListener(e -> {
	            new ProfilePage();
	        });
	        JButton btnViewAll = new JButton("View All Alumni");
	        btnViewAll.setBounds(120, 200, 150, 30);
	        add(btnViewAll);

	        btnViewAll.addActionListener(e -> {
	            new ViewAllAlumniPage();
	        });
	        JButton btnLogout = new JButton("Logout");
	        btnLogout.setBounds(120, 250, 150, 30);
	        add(btnLogout);
	        JButton btnPostJob = new JButton("Post Job");
	        btnPostJob.setBounds(120, 300, 150, 30);
	        add(btnPostJob);

	        btnPostJob.addActionListener(e -> {
	            new PostJobPage();
	        });
	        JButton btnViewJobs = new JButton("View Jobs");
	        btnViewJobs.setBounds(120, 350, 150, 30);
	        add(btnViewJobs);

	        btnViewJobs.addActionListener(e -> {
	            new ViewJobsPage();
	        });
	        JButton btnCreateEvent = new JButton("Create Event");
	        btnCreateEvent.setBounds(120, 500, 150, 30);
	        add(btnCreateEvent);

	        btnCreateEvent.addActionListener(e -> {
	            new CreateEventPage();
	        });

	        JButton btnViewEvents = new JButton("View Events");
	        btnViewEvents.setBounds(120, 550, 150, 30);
	        add(btnViewEvents);

	        btnViewEvents.addActionListener(e -> {
	            new ViewEventsPage();
	        });
	        JButton btnSendMessage = new JButton("Send Message");
	        btnSendMessage.setBounds(120, 600, 150, 30);
	        add(btnSendMessage);

	        btnSendMessage.addActionListener(e -> {
	            new SendMessagePage();
	        });
	        

	        JButton btnViewMessages = new JButton("View Messages");
	        btnViewMessages.setBounds(120, 650, 150, 30);
	        add(btnViewMessages);

	        btnViewMessages.addActionListener(e -> {
	            new ViewMessagesPage();
	        });
	        JButton btnSearchAlumni = new JButton("Search Alumni");
	        btnSearchAlumni.addActionListener(e -> {
	            new SearchAlumniPage();
	        });
	        JButton btnAppliedJobs = new JButton("View Applied Jobs");
	        btnAppliedJobs.setBounds(120, 400, 150, 30);
	        add(btnAppliedJobs);

	        btnAppliedJobs.addActionListener(e -> {
	            new ViewAppliedJobsPage();
	        });
	        JButton btnDashboard = new JButton("Dashboard");
	        btnDashboard.setBounds(120, 450, 150, 30);
	        add(btnDashboard);

	        btnDashboard.addActionListener(e -> {
	            new DashboardPage();
	        });

	        btnLogout.addActionListener(e -> {
	            new LoginForm();
	            dispose();
	        });

	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setVisible(true);
	        
	    }

	    public static void main(String[] args) {
	        new homepage();
	    }
	}

	       
	


