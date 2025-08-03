import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class PatientForm {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Hospital Management - Add Patient");
        frame.setSize(400, 400);
        frame.setLayout(new GridLayout(9, 2));

        JTextField tf1 = new JTextField();
        JTextField tf2 = new JTextField();
        JTextField tf3 = new JTextField();
        JTextField tf4 = new JTextField();
        JTextField tf5 = new JTextField();
        JTextField tf6 = new JTextField();
        JTextField tf7 = new JTextField();

        frame.add(new JLabel("First Name:")); frame.add(tf1);
        frame.add(new JLabel("Last Name:")); frame.add(tf2);
        frame.add(new JLabel("DOB (YYYY-MM-DD):")); frame.add(tf3);
        frame.add(new JLabel("Gender:")); frame.add(tf4);
        frame.add(new JLabel("Address:")); frame.add(tf5);
        frame.add(new JLabel("Phone:")); frame.add(tf6);
        frame.add(new JLabel("Email:")); frame.add(tf7);

        JButton submit = new JButton("Add Patient");
        frame.add(submit);

        submit.addActionListener(e -> {
            try {
                Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital_db",
                    "root",
                    "root123" // Your password here
                );

                String query = "INSERT INTO Patients (first_name, last_name, dob, gender, address, phone, email) VALUES (?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(query);

                stmt.setString(1, tf1.getText());
                stmt.setString(2, tf2.getText());
                stmt.setString(3, tf3.getText());
                stmt.setString(4, tf4.getText());
                stmt.setString(5, tf5.getText());
                stmt.setString(6, tf6.getText());
                stmt.setString(7, tf7.getText());

                stmt.executeUpdate();
                JOptionPane.showMessageDialog(frame, "Patient Added!");

                conn.close();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
