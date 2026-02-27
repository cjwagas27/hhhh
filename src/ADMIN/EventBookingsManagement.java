package ADMIN;

import config.config;
import config.Session;
import main.loginpage;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EventBookingsManagement extends javax.swing.JFrame {

    public EventBookingsManagement() {
     if (!Session.isLoggedIn()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please log in first.");
            new main.loginpage().setVisible(true);
            dispose();
            return;
        }
        initComponents();
        displayBookings();
    }

    private void displayBookings() {
        config con = new config();
        String sql = "SELECT b.id, e.name AS event_name, e.event_date, e.location, " +
                     "u.username, u.email, b.booking_date, b.status " +
                     "FROM tbl_event_bookings b " +
                     "JOIN tbl_events e ON b.event_id = e.id " +
                     "JOIN tbl_user u ON b.user_email = u.email " +
                     "ORDER BY b.booking_date DESC";
        con.displayData(sql, bookingsTable);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        bookingsTable = new javax.swing.JTable();
        acceptBtn = new javax.swing.JButton();
        rejectBtn = new javax.swing.JButton();
        refreshBtn = new javax.swing.JButton();
        backBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(102, 102, 102));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Arial Black", 1, 24));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("EVENT BOOKINGS MANAGEMENT");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 10, 500, 40));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 60));

        bookingsTable.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null, null, null, null, null, null},
                        {null, null, null, null, null, null, null, null},
                        {null, null, null, null, null, null, null, null},
                        {null, null, null, null, null, null, null, null}
                },
                new String [] {
                        "ID", "Event Name", "Event Date", "Location", "Username", "Email", "Booking Date", "Status"
                }
        ));
        jScrollPane1.setViewportView(bookingsTable);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 960, 300));

        acceptBtn.setFont(new java.awt.Font("Arial", 1, 12));
        acceptBtn.setText("APPROVED");
        acceptBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                acceptBtnActionPerformed(evt);
            }
        });
        jPanel1.add(acceptBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 400, 150, 35));

        rejectBtn.setFont(new java.awt.Font("Arial", 1, 12));
        rejectBtn.setText("REJECTED");
        rejectBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rejectBtnActionPerformed(evt);
            }
        });
        jPanel1.add(rejectBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 400, 150, 35));

        refreshBtn.setFont(new java.awt.Font("Arial", 1, 12));
        refreshBtn.setText("REFRESH");
        refreshBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refreshBtnActionPerformed(evt);
            }
        });
        jPanel1.add(refreshBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 400, 120, 35));

        backBtn.setFont(new java.awt.Font("Arial", 1, 12));
        backBtn.setText("BACK TO DASHBOARD");
        backBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backBtnActionPerformed(evt);
            }
        });
        jPanel1.add(backBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 400, 180, 35));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1000, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }

    private void acceptBtnActionPerformed(java.awt.event.ActionEvent evt) {
        int selectedRow = bookingsTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a booking to approve!");
            return;
        }

        int bookingId = Integer.parseInt(bookingsTable.getValueAt(selectedRow, 0).toString());
        config con = new config();
        String sql = "UPDATE tbl_event_bookings SET status = 'Accepted' WHERE id = ?";
        con.updateRecord(sql, bookingId);

        JOptionPane.showMessageDialog(this, "Booking approved successfully!");
        displayBookings();
    }

    private void rejectBtnActionPerformed(java.awt.event.ActionEvent evt) {
        int selectedRow = bookingsTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a booking to reject.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to reject this booking?",
                "Confirm Reject",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            int bookingId = Integer.parseInt(bookingsTable.getValueAt(selectedRow, 0).toString());
            config con = new config();
            String sql = "UPDATE tbl_event_bookings SET status = 'Rejected' WHERE id = ?";
            con.updateRecord(sql, bookingId);

            JOptionPane.showMessageDialog(this, "Booking rejected.");
            displayBookings();
        }
    }

    private void refreshBtnActionPerformed(java.awt.event.ActionEvent evt) {
        displayBookings();
    }

    private void backBtnActionPerformed(java.awt.event.ActionEvent evt) {
        ADMINDASHBOARD admin = new ADMINDASHBOARD();
        admin.setVisible(true);
        this.dispose();
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new EventBookingsManagement().setVisible(true);
            }
        });
    }

    private javax.swing.JButton acceptBtn;
    private javax.swing.JButton backBtn;
    private javax.swing.JTable bookingsTable;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton refreshBtn;
    private javax.swing.JButton rejectBtn;
}
