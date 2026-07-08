package alumniconnect;

import javax.swing.*;
import java.sql.*;

public class SendMessagePage extends JFrame {

    JTextField txtSender, txtReceiver;
    JTextArea txtMessage;

    public SendMessagePage() {
    	UITheme.applyTheme(this);

        setTitle("Send Message");
        setSize(450,350);
        setLayout(null);

        JLabel lblSender = new JLabel("Sender Email");
        lblSender.setBounds(30,30,100,30);
        add(lblSender);

        txtSender = new JTextField();
        txtSender.setBounds(150,30,200,30);
        add(txtSender);

        JLabel lblReceiver = new JLabel("Receiver Email");
        lblReceiver.setBounds(30,80,100,30);
        add(lblReceiver);

        txtReceiver = new JTextField();
        txtReceiver.setBounds(150,80,200,30);
        add(txtReceiver);

        JLabel lblMessage = new JLabel("Message");
        lblMessage.setBounds(30,130,100,30);
        add(lblMessage);

        txtMessage = new JTextArea();
        txtMessage.setBounds(150,130,200,80);
        add(txtMessage);

        JButton btnSend = new JButton("Send");
        btnSend.setBounds(150,240,100,30);
        add(btnSend);

        btnSend.addActionListener(e -> {
            try {
                Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/alumniconnect",
                    "root",
                    "root"
                );

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO messages(sender_email, receiver_email, message_text) VALUES(?,?,?)"
                );

                ps.setString(1, txtSender.getText());
                ps.setString(2, txtReceiver.getText());
                ps.setString(3, txtMessage.getText());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        "Message Sent Successfully!");

                con.close();

            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this,
                        ex.getMessage());
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new SendMessagePage();
    }
}
       
