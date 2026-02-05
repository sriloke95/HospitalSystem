package hospital.management.system;

import javax.swing.*;

public class Reception extends JFrame {

    public Reception() {
        setTitle("Reception Panel");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel welcomeLabel = new JLabel("Welcome to the Reception Panel!", SwingConstants.CENTER);
        add(welcomeLabel);

        setVisible(true);
    }
}
