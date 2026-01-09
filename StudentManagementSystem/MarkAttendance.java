package StudentManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
import java.sql.Statement;
import java.awt.Color;
import java.awt.Font;
import javax.swing.border.LineBorder;

public class MarkAttendance extends javax.swing.JInternalFrame {
    Connection con = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    Statement st = null;

    public MarkAttendance() {
        initComponents();

        // Panel background and rounded border
        jPanel1.setBackground(new Color(255, 204, 153));
        jPanel1.setBorder(new LineBorder(Color.BLACK, 2, true));

        // Buttons color and font
        jButton1.setBackground(new Color(0, 153, 0)); // Green
        jButton1.setForeground(Color.WHITE);
        jButton1.setFont(new Font("Tahoma", Font.BOLD, 14));

        b3.setBackground(new Color(204, 0, 0)); // Red
        b3.setForeground(Color.WHITE);
        b3.setFont(new Font("Tahoma", Font.BOLD, 14));

        // Text fields background
        t1.setBackground(Color.WHITE);
        t2.setBackground(Color.WHITE);
        jComboBox1.setBackground(Color.WHITE);
    }

    // Database connection
    public void connect() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe", "testuser", "test123");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void initComponents() {
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        t1 = new javax.swing.JTextField();
        b3 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        t2 = new javax.swing.JTextField();

        setClosable(true);
        setTitle("Mark Attendance");

        jLabel1.setText("Student RollNo:-");
        jLabel2.setText("Attendance Month:-");
        jLabel3.setText("No Of Days Present:-");

        b3.setText("Clear");
        b3.addActionListener(evt -> b3ActionPerformed(evt));

        jButton1.setText("Mark Attendance");
        jButton1.addActionListener(evt -> jButton1ActionPerformed(evt));

        jComboBox1.setModel(new DefaultComboBoxModel<>(new String[]{
                "--Select Month--", "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
        }));

        // Layout
        GroupLayout jPanel1Layout = new GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20)
                .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addGap(20)
                .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                    .addComponent(t1)
                    .addComponent(jComboBox1, 0, 240, Short.MAX_VALUE)
                    .addComponent(t2))
                .addContainerGap(50, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(50)
                .addComponent(jButton1)
                .addGap(50)
                .addComponent(b3)
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30)
                .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(t1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(20)
                .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jComboBox1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(20)
                .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(t2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(30)
                .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(b3))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }

    private void b3ActionPerformed(java.awt.event.ActionEvent evt) {
        t1.setText("");
        t2.setText("");
        jComboBox1.setSelectedIndex(0);
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String rollno = t1.getText().trim();
            String attemonth = jComboBox1.getSelectedItem().toString();
            String daysText = t2.getText().trim();

            // Input validations
            if (rollno.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Student Roll No.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (attemonth.equals("--Select Month--")) {
                JOptionPane.showMessageDialog(this, "Please select Attendance Month.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (daysText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Number of Days Present.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int noofdayspresent = Integer.parseInt(daysText);
            int totaldays;

            switch (attemonth) {
                case "January": case "March": case "May": case "July":
                case "August": case "October": case "December":
                    totaldays = 31; break;
                case "February": totaldays = 28; break;
                default: totaldays = 30;
            }

            if (noofdayspresent > totaldays) {
                JOptionPane.showMessageDialog(this,
                        "Number of days present cannot be more than total days in " + attemonth + " (" + totaldays + ")",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Connect to DB
            connect();

            // ✅ Check if student exists
            String checkSql = "SELECT StuId FROM StudentDetails WHERE StuId = ?";
            try (PreparedStatement checkPst = con.prepareStatement(checkSql)) {
                checkPst.setString(1, rollno);
                ResultSet rs = checkPst.executeQuery();
                if (!rs.next()) {
                    JOptionPane.showMessageDialog(this, "Student not found! Cannot mark attendance.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // Insert attendance
            String sql = "INSERT INTO StudentAttendance (stuid, attendancemonth, noofdayspresent, noofdaysmonth) VALUES (?, ?, ?, ?)";
            pst = con.prepareStatement(sql);
            pst.setString(1, rollno);
            pst.setString(2, attemonth);
            pst.setInt(3, noofdayspresent);
            pst.setInt(4, totaldays);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Attendance Marked Successfully");

            // Clear fields
            t1.setText("");
            t2.setText("");
            jComboBox1.setSelectedIndex(0);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for Days Present.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try { if(pst != null) pst.close(); } catch(Exception e) {}
            try { if(con != null) con.close(); } catch(Exception e) {}
        }
    }


    // Variables
    private JButton b3;
    private JButton jButton1;
    private JComboBox<String> jComboBox1;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JLabel jLabel3;
    private JPanel jPanel1;
    private JTextField t1;
    private JTextField t2;
}
