package StudentManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.awt.Color;
import java.awt.Font;
import javax.swing.GroupLayout.Alignment;
import javax.swing.GroupLayout;

public class LoginForm extends javax.swing.JFrame {

    Connection con = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    public LoginForm() {
        initComponents();
        setLocationRelativeTo(null); // Center the window

        // Panel background
        jPanel1.setBackground(new Color(255, 204, 153));

        // Buttons styling
        jButton1.setBackground(new Color(0, 153, 0)); // Dark Green
        jButton1.setForeground(Color.WHITE);
        jButton1.setFont(new Font("Tahoma", Font.BOLD, 14));

        jButton2.setBackground(new Color(204, 0, 0)); // Dark Red
        jButton2.setForeground(Color.WHITE);
        jButton2.setFont(new Font("Tahoma", Font.BOLD, 14));

        // Heading styling
        headingLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
        headingLabel.setForeground(new Color(0, 0, 102)); // Dark Blue
    }

    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        headingLabel = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        t1 = new javax.swing.JTextField();
        t2 = new javax.swing.JPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        headingLabel.setText("ADMINISTRATION LOGIN");
        headingLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        jButton1.setText("Login");
        jButton1.addActionListener(evt -> loginAction());

        jButton2.setText("Clear");
        jButton2.addActionListener(evt -> {
            t1.setText("");
            t2.setText("");
        });

        jLabel1.setText("Username:-");
        jLabel2.setText("Password:-");

        GroupLayout jPanel1Layout = new GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
                    .addComponent(headingLabel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(50)
                        .addGroup(jPanel1Layout.createParallelGroup(Alignment.TRAILING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2))
                        .addGap(20)
                        .addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING, false)
                            .addComponent(t1, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE)
                            .addComponent(t2, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(50, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(100)
                        .addComponent(jButton1, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                        .addGap(30)
                        .addComponent(jButton2, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(50, Short.MAX_VALUE))))
        );

        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20)
                .addComponent(headingLabel)
                .addGap(35)
                .addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
                    .addComponent(t1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(30)
                .addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(t2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(65)
                .addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2))
                .addContainerGap(57, Short.MAX_VALUE))
        );

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(Alignment.LEADING)
            .addComponent(jPanel1, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 350, Short.MAX_VALUE)
        );

        pack();
    }

    private void loginAction() {
        if (t1.getText().trim().isEmpty() || t2.getPassword().length == 0) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password");
            return;
        }

        String sql = "SELECT * FROM stulogin WHERE userid = ? AND passwd = ?";

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            try (Connection con = DriverManager.getConnection(
                     "jdbc:oracle:thin:@localhost:1521:xe", "testuser", "test123");
                 PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, t1.getText().trim());
                pst.setString(2, new String(t2.getPassword()));

                try (ResultSet rs = pst.executeQuery()) {
                    if (rs.next()) {
                        this.setVisible(false);
                        new MainForm().setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog(this, "Invalid username or password");
                    }
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new LoginForm().setVisible(true));
    }

    // Variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel headingLabel;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField t1;
    private javax.swing.JPasswordField t2;
}
