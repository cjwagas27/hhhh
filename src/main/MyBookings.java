package main;

import config.config;
import config.Session;
import javax.swing.*;

public class MyBookings extends javax.swing.JFrame {

    public MyBookings() {
        if (!Session.isLoggedIn()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please log in first.");
            new main.loginpage().setVisible(true);
            dispose();
            return;
        }
        initComponents();
        displayMyBookings();
    }

    private void displayMyBookings() {
        String email = Session.getUsername();
        if (email == null) {
            return;
        }
        config con = new config();
        String sql = "SELECT b.id, e.name, e.event_date, e.location, b.booking_date, b.status " +
                "FROM tbl_event_bookings b " +
                "JOIN tbl_events e ON b.event_id = e.id " +
                "WHERE b.user_email = ? ORDER BY e.event_date";
        con.displayData(sql, bookingsTable, email);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        bookingsTable = new javax.swing.JTable();
        backBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        bookingsTable.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null, null, null, null},
                        {null, null, null, null, null, null},
                        {null, null, null, null, null, null},
                        {null, null, null, null, null, null}
                },
                new String [] {
                        "ID", "Event", "Event Date", "Location", "Booking Date", "Status"
                }
        ));
        jScrollPane1.setViewportView(bookingsTable);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 860, 380));

        cancelBtn = new javax.swing.JButton();
        cancelBtn.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        cancelBtn.setText("CANCEL BOOKING");
        cancelBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelBtnActionPerformed(evt);
            }
        });
        jPanel1.add(cancelBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 420, 150, 30));

        backBtn.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        backBtn.setText("BACK");
        backBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backBtnActionPerformed(evt);
            }
        });
        jPanel1.add(backBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 420, 90, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 470, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }

    private void backBtnActionPerformed(java.awt.event.ActionEvent evt) {
        new UserDashboard().setVisible(true);
        this.dispose();
    }

    private void cancelBtnActionPerformed(java.awt.event.ActionEvent evt) {
        int row = bookingsTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a booking to cancel.");
            return;
        }
        int id = (int) bookingsTable.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Cancel this booking?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            config con = new config();
            String sql = "UPDATE tbl_event_bookings SET status='Cancelled' WHERE id=?";
            con.addRecord(sql, id);
            displayMyBookings();
            JOptionPane.showMessageDialog(this, "Booking cancelled.");
        }
    }

    // Variables declaration
    private javax.swing.JButton backBtn;
    private javax.swing.JButton cancelBtn;
    private javax.swing.JTable bookingsTable;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration
}
