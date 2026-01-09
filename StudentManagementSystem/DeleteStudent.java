package StudentManagementSystem;

import javax.swing.*;
import net.proteanit.sql.DbUtils;
import java.awt.*;
import java.sql.*;

public class DeleteStudent extends JInternalFrame {

    private Connection con = null;
    private JTextField t1;
    private JTable table;
    private JButton btnDelete, btnClear, btnSearch;

    public DeleteStudent() {
        initComponents();
    }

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
    private void clearFields() {
        t1.setText(""); // Clear Roll Number
        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][] {}, // empty data
            new String[] { "Student RollNo", "StudentFirstName", "StudentLastName", 
                           "StudentAddress", "StudentContactNo", "StudentParentName" }
        ));
        t1.requestFocus(); // Focus on RollNo field
    }


    private void initComponents() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(255, 204, 153));

        JLabel lblRoll = new JLabel("Student RollNo:-");
        t1 = new JTextField(15);

        btnSearch = new JButton("Search Student Details");
        btnDelete = new JButton("Delete Student Details");
        btnClear = new JButton("Clear");
        
        btnSearch.setBackground(new Color(13, 110, 253)); // Blue
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFocusPainted(false);

        btnDelete.setBackground(new Color(220, 53, 69)); // Red
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFocusPainted(false);

        btnClear.setBackground(new Color(253, 126, 20)); // Orange
        btnClear.setForeground(Color.WHITE);
        btnClear.setFocusPainted(false);

        table = new JTable();
        
        String[] columns = { "Student RollNo", "Student FirstName", "Student LastName",
                "Student Address", "Student ContactNo", "Student ParentName" };

//Initialize table with empty data but headers
table = new JTable(new javax.swing.table.DefaultTableModel(
   new Object[][] {}, // empty rows
   columns
));

        JScrollPane scrollPane = new JScrollPane(table);

        // Button Actions
        btnSearch.addActionListener(evt -> searchStudent());
        btnDelete.addActionListener(evt -> deleteStudent());
        btnClear.addActionListener(evt -> t1.setText(""));
        btnClear.addActionListener(evt -> clearFields());


        // Layout
        GroupLayout layout = new GroupLayout(panel);
        panel.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblRoll)
                    .addComponent(t1, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE)
                    .addGap(10)
                    .addComponent(btnSearch)
                    .addGap(10)
                    .addComponent(btnDelete)
                    .addGap(10)
                    .addComponent(btnClear))
                .addComponent(scrollPane)
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRoll)
                    .addComponent(t1)
                    .addComponent(btnSearch)
                    .addComponent(btnDelete)
                    .addComponent(btnClear))
                .addComponent(scrollPane, GroupLayout.PREFERRED_SIZE, 250, GroupLayout.PREFERRED_SIZE)
        );

        GroupLayout mainLayout = new GroupLayout(getContentPane());
        getContentPane().setLayout(mainLayout);
        mainLayout.setHorizontalGroup(mainLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(panel));
        mainLayout.setVerticalGroup(mainLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(panel));

        setClosable(true);
        setTitle("Delete Student Details");
        pack();
    }

    private void searchStudent() {
        if (t1.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Roll Number!");
            return;
        }

        try {
            connect();
            String sql = "SELECT * FROM StudentDetails WHERE StuId = ?";
            try (PreparedStatement pst = con.prepareStatement(sql)) {
                pst.setString(1, t1.getText().trim());
                ResultSet rs = pst.executeQuery();

                if (!rs.isBeforeFirst()) { // check if ResultSet is empty
                    JOptionPane.showMessageDialog(this, "No student found with Roll Number: " + t1.getText().trim());
                    // Clear table if needed
                    table.setModel(new javax.swing.table.DefaultTableModel(
                            new Object[][] {},
                            new String[] { "Student RollNo", "Student FirstName", "Student LastName",
                                    "Student Address", "Student ContactNo", "Student ParentName" }
                    ));
                } else {
                    table.setModel(DbUtils.resultSetToTableModel(rs));
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void deleteStudent() {
        if(t1.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this, "Please enter a Roll Number!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if(confirm != JOptionPane.YES_OPTION) return;

        try {
            connect();
            String sql = "DELETE FROM StudentDetails WHERE StuId = ?";
            try (PreparedStatement pst = con.prepareStatement(sql)) {
                pst.setString(1, t1.getText().trim());
                int i = pst.executeUpdate();
                if (i > 0) {
                    JOptionPane.showMessageDialog(this, "Record Deleted Successfully!");
                    clearFields(); // Clear input and table
                } else {
                    JOptionPane.showMessageDialog(this, "No student found with this Roll Number.");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
