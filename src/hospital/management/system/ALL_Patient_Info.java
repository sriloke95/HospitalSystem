package hospital.management.system;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;

import javax.swing.*;
import javax.swing.table.JTableHeader;

import net.proteanit.sql.DbUtils;

public class ALL_Patient_Info extends JFrame {

    public ALL_Patient_Info() {
        setTitle("All Patient Information");

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 890, 590);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBounds(10, 40, 870, 450);
        table.setBackground(Color.WHITE);
        table.setFont(new Font("Tahoma", Font.PLAIN, 12));
        table.setRowHeight(22);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 40, 870, 450);
        panel.add(scrollPane);

        // Column Headers
        String[] headers = {"ID", "Number", "Name", "Gender", "Disease", "Room", "Time", "Deposit"};
        int[] xPositions = {31, 120, 220, 330, 430, 530, 630, 730};

        for (int i = 0; i < headers.length; i++) {
            JLabel label = new JLabel(headers[i]);
            label.setBounds(xPositions[i], 11, 100, 14);
            label.setFont(new Font("Tahoma", Font.BOLD, 14));
            panel.add(label);
        }

        // Fetch Data from DB
        try {
            conn c = new conn(); // assumes conn.connection or conn.statement is available
            String query = "SELECT * FROM Patient_Info";
            ResultSet resultSet = c.statement.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading patient data.");
        }

        JButton backButton = new JButton("BACK");
        backButton.setBounds(380, 510, 120, 30);
        backButton.setBackground(Color.BLACK);
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(backButton);

        backButton.addActionListener(e -> setVisible(false));

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setUndecorated(true); // Optional: Remove title bar
        setSize(900, 600);
        setLocationRelativeTo(null); // Center on screen
        setLayout(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ALL_Patient_Info();
    }
}
