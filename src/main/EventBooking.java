package main;

import config.config;
import config.Session;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class EventBooking extends javax.swing.JFrame {

    public EventBooking() {
        initComponents();
        createBookingTable();
        loadEvents();
        displayMyBookings();
    }

    private void createBookingTable() {
        try (Connection conn = config.connectDB();
             PreparedStatement pstmt = conn.prepareStatement(
                     "CREATE TABLE IF NOT EXISTS tbl_event_bookings (" +
                             "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                             "event_id INTEGER NOT NULL, " +
                             "user_email TEXT NOT NULL, " +
                             "booking_date TEXT NOT NULL, " +
                             "status TEXT DEFAULT 'Booked'," +
                             "FOREIGN KEY(event_id) REFERENCES tbl_events(id)" +
                             ")")) {
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error creating event bookings table: " + e.getMessage());
        }
    }

    private void loadEvents() {
        try (Connection conn = config.connectDB();
             PreparedStatement pstmt = conn.prepareStatement(
                     "SELECT id, name, event_date, location, status FROM tbl_events WHERE status IN ('Upcoming','Ongoing') ORDER BY event_date");
             ResultSet rs = pstmt.executeQuery()) {

            eventsCombo.removeAllItems();
            while (rs.next()) {
                String item = rs.getInt("id") + " - " + rs.getString("name") +
                        " (" + rs.getString("event_date") + " @ " + rs.getString("location") + ")";
                eventsCombo.addItem(item);
            }
        } catch (SQLException e) {
            System.out.println("Error loading events: " + e.getMessage());
        }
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
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        eventsCombo = new javax.swing.JComboBox<>();
        bookBtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        bookingsTable = new javax.swing.JTable();
        backBtn = new javax.swing.JButton();
        refreshBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(102, 102, 102));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Arial Black", 1, 24));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("BOOK EVENTS");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 10, 300, 40));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 900, 60));

        jPanel3.setBackground(new java.awt.Color(240, 240, 240));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("Select Event"));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Arial", 1, 12));
        jLabel2.setText("Available Events:");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 120, 25));

        eventsCombo.setFont(new java.awt.Font("Arial", 0, 12));
        jPanel3.add(eventsCombo, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 30, 380, 25));

        bookBtn.setFont(new java.awt.Font("Arial", 1, 12));
        bookBtn.setText("BOOK SELECTED EVENT");
        bookBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookBtnActionPerformed(evt);
            }
        });
        jPanel3.add(bookBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 70, 200, 30));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 540, 130));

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

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 860, 170));

        backBtn.setFont(new java.awt.Font("Arial", 1, 12));
        backBtn.setText("BACK");
        backBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backBtnActionPerformed(evt);
            }
        });
        jPanel1.add(backBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 410, 90, 30));

        refreshBtn.setFont(new java.awt.Font("Arial", 1, 12));
        refreshBtn.setText("REFRESH");
        refreshBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refreshBtnActionPerformed(evt);
            }
        });
        jPanel1.add(refreshBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 410, 100, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }

    private void bookBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (eventsCombo.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(this, "Please select an event to book.");
            return;
        }

        String email = Session.getUsername();
        if (email == null) {
            JOptionPane.showMessageDialog(this, "Session expired. Please log in again.");
            return;
        }

        String selected = eventsCombo.getSelectedItem().toString();
        // Format: "id - name (date @ location)"
        String[] parts = selected.split(" - ");
        int eventId;
        try {
            eventId = Integer.parseInt(parts[0].trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid event selection.");
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String bookingDate = sdf.format(new Date());

        config con = new config();
        String sql = "INSERT INTO tbl_event_bookings (event_id, user_email, booking_date, status) VALUES (?, ?, ?, ?)";
        con.addRecord(sql, eventId, email, bookingDate, "Booked");

        JOptionPane.showMessageDialog(this, "Event booked successfully!");
        displayMyBookings();
    }

    private void backBtnActionPerformed(java.awt.event.ActionEvent evt) {
        UserDashboard dashboard = new UserDashboard();
        dashboard.setVisible(true);
        this.dispose();
    }

    private void refreshBtnActionPerformed(java.awt.event.ActionEvent evt) {
        loadEvents();
        displayMyBookings();
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new EventBooking().setVisible(true);
            }
        });
    }

    private javax.swing.JButton backBtn;
    private javax.swing.JButton bookBtn;
    private javax.swing.JTable bookingsTable;
    private javax.swing.JComboBox<String> eventsCombo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton refreshBtn;
}

