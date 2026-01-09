package StudentManagementSystem;

import java.sql.*;
import javax.swing.*;
import java.awt.*;
import net.proteanit.sql.DbUtils;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;

public class UpdateStudent extends javax.swing.JInternalFrame {

    Connection con = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    public UpdateStudent() {
        initComponents();
       // Load table initially
    }

    public void connect() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe", "testuser", "test123");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Connection Error: " + e.getMessage());
        }
    }

    public void bind2() {
        String srollno = t1.getText().trim();
        if (srollno.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Roll No!");
            return;
        }

        try {
            connect();
            String sql = "SELECT StudentFirstname, StudentLastname, StudentAddress, StudentContactNo, StudentParenName "
                       + "FROM StudentDetails WHERE StuId = ?";
            pst = con.prepareStatement(sql);
            pst.setString(1, srollno);
            rs = pst.executeQuery();

            if (rs.next()) {
                t2.setText(rs.getString("StudentFirstname"));
                t3.setText(rs.getString("StudentLastname"));
                t4.setText(rs.getString("StudentAddress"));
                t5.setText(rs.getString("StudentContactNo"));
                t6.setText(rs.getString("StudentParenName"));

                t2.setEditable(true);
                t3.setEditable(true);
                t4.setEditable(true);
                t5.setEditable(true);
                t6.setEditable(true);
            } else {
                JOptionPane.showMessageDialog(this, "No student found with this Roll No!");
                clearFields();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        } finally {
            try { if(rs != null) rs.close(); } catch (Exception e) {}
            try { if(pst != null) pst.close(); } catch (Exception e) {}
            try { if(con != null) con.close(); } catch (Exception e) {}
        }
    }

    public void bind() {
        try {
            connect();
            String sql = "SELECT * FROM StudentDetails";
            pst = con.prepareStatement(sql);
            rs = pst.executeQuery();
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        } finally {
            try { if(rs != null) rs.close(); } catch (Exception e) {}
            try { if(pst != null) pst.close(); } catch (Exception e) {}
            try { if(con != null) con.close(); } catch (Exception e) {}
        }
    }

    private void clearFields() {
        t1.setText("");
        t2.setText("");
        t3.setText("");
        t4.setText("");
        t5.setText("");
        t6.setText("");
        t2.setEditable(false);
        t3.setEditable(false);
        t4.setEditable(false);
        t5.setEditable(false);
        t6.setEditable(false);
    }

    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        t1 = new javax.swing.JTextField();
        t2 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        t3 = new javax.swing.JTextField();
        t5 = new javax.swing.JTextField();
        t6 = new javax.swing.JTextField();
        b1 = new JButton("Update Student Details");
        b3 = new JButton("Clear");
        jScrollPane1 = new JScrollPane();
        t4 = new JTextArea();
        jScrollPane2 = new JScrollPane();
        table = new JTable();
        jButton1 = new JButton("Search Student Details");

        setClosable(true);
        setTitle("Student Details Update Form");

        jPanel1.setBackground(new Color(255, 204, 153));

        jLabel1.setText("Student RollNo:-");
        jLabel2.setText("Student First Name-");
        jLabel3.setText("Student Last Name:-");
        jLabel4.setText("Student Contact No:-");
        jLabel5.setText("Student Address:-");
        jLabel7.setText("Student Parent Name:-");

        t2.setEditable(false);
        t3.setEditable(false);
        t4.setEditable(false);
        t5.setEditable(false);
        t6.setEditable(false);
        t4.setColumns(20);
        t4.setRows(5);
        jScrollPane1.setViewportView(t4);

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"RollNo", "FirstName", "LastName", "Address", "ContactNo", "ParentName"}
        ));
        jScrollPane2.setViewportView(table);

        // Button colors
        b1.setBackground(new Color(0, 102, 204)); // Blue
        b1.setForeground(Color.WHITE);
        jButton1.setBackground(new Color(0, 153, 0)); // Green
        jButton1.setForeground(Color.WHITE);
        b3.setBackground(new Color(204, 0, 0)); // Red
        b3.setForeground(Color.WHITE);

        // Button actions
        b1.addActionListener(evt -> updateStudent());
        b3.addActionListener(evt -> clearFields());
        jButton1.addActionListener(evt -> bind2());

        // Layout code (simplified for brevity)
        GroupLayout jPanel1Layout = new GroupLayout(jPanel1);
        jPanel1Layout.setHorizontalGroup(
        	jPanel1Layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(jPanel1Layout.createSequentialGroup()
        			.addGap(15)
        			.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
        				.addComponent(jScrollPane2, GroupLayout.DEFAULT_SIZE, 749, Short.MAX_VALUE)
        				.addGroup(jPanel1Layout.createSequentialGroup()
        					.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
        						.addComponent(jLabel1)
        						.addComponent(jLabel2)
        						.addComponent(jLabel3)
        						.addComponent(jLabel7))
        					.addGap(10)
        					.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
        						.addComponent(t1, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE)
        						.addComponent(t2, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE)
        						.addComponent(t3, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE)
        						.addComponent(t6, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE))
        					.addGap(30)
        					.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
        						.addComponent(jLabel5)
        						.addComponent(jLabel4))
        					.addGap(10)
        					.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
        						.addComponent(t5, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE)
        						.addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE))
        					.addGap(30)
        					.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
        						.addComponent(b3)
        						.addComponent(jButton1)
        						.addComponent(b1))))
        			.addGap(15))
        );
        jPanel1Layout.setVerticalGroup(
        	jPanel1Layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(jPanel1Layout.createSequentialGroup()
        			.addGap(20)
        			.addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(jLabel1)
        				.addComponent(t1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        				.addComponent(jLabel5)
        				.addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
        				.addGroup(jPanel1Layout.createSequentialGroup()
        					.addComponent(jButton1)
        					.addPreferredGap(ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
        					.addComponent(b1)
        					.addGap(3)))
        			.addGap(10)
        			.addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(jLabel2)
        				.addComponent(t2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
        			.addGap(5)
        			.addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(jLabel3)
        				.addComponent(t3, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
        			.addGap(5)
        			.addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(jLabel7)
        				.addComponent(t6, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        				.addComponent(jLabel4)
        				.addComponent(t5, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        				.addComponent(b3))
        			.addGap(48)
        			.addComponent(jScrollPane2, GroupLayout.PREFERRED_SIZE, 250, GroupLayout.PREFERRED_SIZE)
        			.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1.setLayout(jPanel1Layout);

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }

    private void updateStudent() {
        String rollno = t1.getText().trim();
        if (rollno.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Roll No!");
            return;
        }

        try {
            connect();
            String sql = "UPDATE StudentDetails SET StudentFirstname=?, StudentLastName=?, StudentAddress=?, StudentContactNo=?, StudentParenName=? WHERE StuId=?";
            pst = con.prepareStatement(sql);
            pst.setString(1, t2.getText());
            pst.setString(2, t3.getText());
            pst.setString(3, t4.getText());
            pst.setString(4, t5.getText());
            pst.setString(5, t6.getText());
            pst.setString(6, rollno);

            int i = pst.executeUpdate();
            if (i > 0) {
                JOptionPane.showMessageDialog(this, i + " Record(s) updated successfully!");
                bind(); // refresh table
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "No record found to update!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        } finally {
            try { if(pst != null) pst.close(); } catch(Exception e) {}
            try { if(con != null) con.close(); } catch(Exception e) {}
        }
    }

    // Variables
    private JButton b1, b3, jButton1;
    private JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, jLabel7;
    private JPanel jPanel1;
    private JScrollPane jScrollPane1, jScrollPane2;
    private JTextField t1, t2, t3, t5, t6;
    private JTextArea t4;
    private JTable table;
}
