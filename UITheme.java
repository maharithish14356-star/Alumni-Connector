package alumniconnect;

import javax.swing.*;
import java.awt.*;

public class UITheme {

    public static void applyTheme(JFrame frame) {

        // Frame background
        frame.getContentPane().setBackground(new Color(245, 247, 250));

        // Font for all components
        Font font = new Font("Segoe UI", Font.PLAIN, 14);

        UIManager.put("Label.font", font);
        UIManager.put("Button.font", font);
        UIManager.put("TextField.font", font);
        UIManager.put("PasswordField.font", font);
        UIManager.put("ComboBox.font", font);
        UIManager.put("Table.font", font);

        // Apply styles to components already on frame
        for (Component c : frame.getContentPane().getComponents()) {

            if (c instanceof JButton) {
                JButton btn = (JButton) c;

                btn.setBackground(new Color(0, 102, 204));
                btn.setForeground(Color.WHITE);
                btn.setFocusPainted(false);
                btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            }

            if (c instanceof JTextField) {
                c.setBackground(Color.WHITE);
                c.setFont(font);
            }

            if (c instanceof JPasswordField) {
                c.setBackground(Color.WHITE);
                c.setFont(font);
            }

            if (c instanceof JLabel) {
                c.setForeground(new Color(30, 30, 30));
                c.setFont(font);
            }
        }
    }
}