import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class OEP extends JFrame implements ActionListener {

    // Form components
    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9;
    JTextField t1, t2, t3, t4, t5, t6, t7;
    JRadioButton r1, r2;
    JComboBox<String> c1, c2;
    JButton b1, b2;

    public OEP() {
        setTitle("Student Registration Form");
        setSize(600, 500);
        setLayout(null);

        // Labels
        l1 = new JLabel("Academic Term:");
        l2 = new JLabel("Name:");
        l3 = new JLabel("Enrollment No:");
        l4 = new JLabel("Gender:");
        l5 = new JLabel("Branch:");
        l6 = new JLabel("Year:");
        l7 = new JLabel("Address:");
        l8 = new JLabel("Contact:");
        l9 = new JLabel("Email:");

        // Positioning labels
        l1.setBounds(50, 30, 120, 20);
        l2.setBounds(50, 60, 120, 20);
        l3.setBounds(50, 90, 120, 20);
        l4.setBounds(50, 120, 120, 20);
        l5.setBounds(50, 150, 120, 20);
        l6.setBounds(50, 180, 120, 20);
        l7.setBounds(50, 210, 120, 20);
        l8.setBounds(50, 240, 120, 20);
        l9.setBounds(50, 270, 120, 20);

        // Text fields
        t1 = new JTextField();
        t2 = new JTextField();
        t3 = new JTextField();
        t4 = new JTextField();
        t5 = new JTextField();
        t6 = new JTextField();
        t7 = new JTextField();

        t1.setBounds(180, 30, 150, 20);
        t2.setBounds(180, 60, 150, 20);
        t3.setBounds(180, 90, 150, 20);
        t4.setBounds(180, 210, 150, 20);
        t5.setBounds(180, 240, 150, 20);
        t6.setBounds(180, 270, 150, 20);

        // Gender radio buttons
        r1 = new JRadioButton("Male");
        r2 = new JRadioButton("Female");
        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);

        r1.setBounds(180, 120, 70, 20);
        r2.setBounds(260, 120, 80, 20);

        // Branch combo
        String branches[] = {"CSE", "IT", "Mechanical", "Civil", "Electrical"};
        c1 = new JComboBox<>(branches);
        c1.setBounds(180, 150, 150, 20);

        // Year combo
        String years[] = {"First", "Second", "Third", "Final"};
        c2 = new JComboBox<>(years);
        c2.setBounds(180, 180, 150, 20);

        // Buttons
        b1 = new JButton("Save");
        b2 = new JButton("Clear");
        b1.setBounds(100, 320, 100, 30);
        b2.setBounds(220, 320, 100, 30);

        // Add components
        add(l1); add(t1);
        add(l2); add(t2);
        add(l3); add(t3);
        add(l4); add(r1); add(r2);
        add(l5); add(c1);
        add(l6); add(c2);
        add(l7); add(t4);
        add(l8); add(t5);
        add(l9); add(t6);
        add(b1); add(b2);

        // Action listeners
        b1.addActionListener(this);
        b2.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            saveData();
        } else if (e.getSource() == b2) {
            clearForm();
        }
    }

    void saveData() {
        String academic_term = t1.getText();
        String sname = t2.getText();
        String enrollment_no = t3.getText();
        String gender = r1.isSelected() ? "Male" : "Female";
        String branch = (String) c1.getSelectedItem();
        String year_val = (String) c2.getSelectedItem();
        String address_val = t4.getText();
        String contact = t5.getText();
        String email = t6.getText();

        // Simple validation
        if (contact.length() != 10) {
            JOptionPane.showMessageDialog(this, "Contact number must be 10 digits.");
            return;
        }

        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect DB
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ajp?useSSL=false&serverTimezone=UTC",
                "root", "YOUR_PASSWORD"
            );

            // Insert query
            String query = "INSERT INTO regform (academic_term, sname, enrollment_no, gender, branch, year_val, address_val, contact, email) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, academic_term);
            ps.setString(2, sname);
            ps.setString(3, enrollment_no);
            ps.setString(4, gender);
            ps.setString(5, branch);
            ps.setString(6, year_val);
            ps.setString(7, address_val);
            ps.setString(8, contact);
            ps.setString(9, email);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Record saved successfully.");

            ps.close();
            con.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    void clearForm() {
        t1.setText("");
        t2.setText("");
        t3.setText("");
        t4.setText("");
        t5.setText("");
        t6.setText("");
        r1.setSelected(false);
        r2.setSelected(false);
        c1.setSelectedIndex(0);
        c2.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        new OEP();
    }
}
