package StudentManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import javax.swing.GroupLayout.Alignment;

public class AddStudent extends JInternalFrame {

    // DB variables
    private Connection con = null;

    // UI components
    private JPanel jPanel1;
    private JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, jLabel7;
    private JTextField t1, t2, t3, t5, t6;
    private JTextArea t4;
    private JScrollPane jScrollPane1;
    private JButton b1, b2;

    public AddStudent() {
        initComponents();
    }

    // Connect to Oracle DB
    private void connect() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe",
                    "testuser",
                    "test123"
            );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Connection Error: " + e.getMessage());
        }
    }

    private void initComponents() {
        jPanel1 = new JPanel();
        jPanel1.setBackground(new Color(255, 204, 153));

        // Labels
        jLabel1 = new JLabel("Student RollNo:-");
        jLabel2 = new JLabel("Student First Name:-");
        jLabel3 = new JLabel("Student Last Name:-");
        jLabel4 = new JLabel("Student Contact No:-");
        jLabel5 = new JLabel("Student Address:-");
        jLabel7 = new JLabel("Student Parent Name:-");

        // Text fields
        t1 = new JTextField();
        t2 = new JTextField();
        t3 = new JTextField();
        t5 = new JTextField();
        t6 = new JTextField();
        t4 = new JTextArea(5, 20);
        jScrollPane1 = new JScrollPane(t4);

        // Buttons
        b1 = new JButton("Add Student Details");
        b2 = new JButton("Clear");

        b1.setBackground(new Color(0, 102, 204));
        b1.setForeground(Color.WHITE);
        b2.setBackground(new Color(204, 0, 0));
        b2.setForeground(Color.WHITE);

        // Button actions
        b1.addActionListener(evt -> addStudentAction());
        b2.addActionListener(evt -> clearFields());

        // Layout
        GroupLayout layout = new GroupLayout(jPanel1);
        jPanel1.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel1)
                                        .addComponent(jLabel2)
                                        .addComponent(jLabel3)
                                        .addComponent(jLabel5)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel7))
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(t1)
                                        .addComponent(t2)
                                        .addComponent(t3)
                                        .addComponent(jScrollPane1)
                                        .addComponent(t5)
                                        .addComponent(t6)))
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(b1, 150, 150, 150)
                                .addGap(30)
                                .addComponent(b2, 100, 100, 100))
        );

        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel1)
                                .addComponent(t1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel2)
                                .addComponent(t2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel3)
                                .addComponent(t3, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel5)
                                .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel4)
                                .addComponent(t5, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel7)
                                .addComponent(t6, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addGap(20)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(b1)
                                .addComponent(b2))
        );

        GroupLayout mainLayout = new GroupLayout(getContentPane());
        mainLayout.setHorizontalGroup(
        	mainLayout.createParallelGroup(Alignment.LEADING)
        		.addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, 552, Short.MAX_VALUE)
        );
        mainLayout.setVerticalGroup(
        	mainLayout.createParallelGroup(Alignment.LEADING)
        		.addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, 481, Short.MAX_VALUE)
        );
        getContentPane().setLayout(mainLayout);

        setClosable(true);
        setTitle("Student Details Form");
        pack();
    }

    // Add student action
    private void addStudentAction() {
        try {
            String rollno = t1.getText().trim();
            String fname = t2.getText().trim();
            String lname = t3.getText().trim();
            String add = t4.getText().trim();
            String cont = t5.getText().trim();
            String pname = t6.getText().trim();

            // Validation
            if (rollno.isEmpty() || fname.isEmpty() || lname.isEmpty() || cont.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields!");
                return;
            }
            if (!cont.matches("\\d{10}")) {
                JOptionPane.showMessageDialog(this, "Enter a valid 10-digit contact number!");
                return;
            }

            connect();
            String sql = "INSERT INTO StudentDetails VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement pst = con.prepareStatement(sql)) {
                pst.setString(1, rollno);
                pst.setString(2, fname);
                pst.setString(3, lname);
                pst.setString(4, add);
                pst.setString(5, cont);
                pst.setString(6, pname);

                int i = pst.executeUpdate();
                JOptionPane.showMessageDialog(this, i + " Record Added Successfully!");
                
                clearFields();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // Clear all fields
    private void clearFields() {
        t1.setText("");
        t2.setText("");
        t3.setText("");
        t4.setText("");
        t5.setText("");
        t6.setText("");
        t1.requestFocus();
    }
}
