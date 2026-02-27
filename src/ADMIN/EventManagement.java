package ADMIN;

import config.config;
import config.Session;
import main.loginpage;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EventManagement extends javax.swing.JFrame {

    public EventManagement() {
        // session guard
       if (!Session.isLoggedIn()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please log in first.");
            new main.loginpage().setVisible(true);
            dispose();
            return;
        }
        initComponents();
        createEventsTable();
        displayEvents();
    }

    private void createEventsTable() {
        try (Connection conn = config.connectDB();
             PreparedStatement pstmt = conn.prepareStatement(
                     "CREATE TABLE IF NOT EXISTS tbl_events (" +
                             "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                             "name TEXT NOT NULL, " +
                             "event_date TEXT NOT NULL, " +
                             "location TEXT NOT NULL, " +
                             "description TEXT, " +
                             "status TEXT DEFAULT 'Upcoming'" +
                             ")")) {
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error creating events table: " + e.getMessage());
        }
    }

    private void displayEvents() {
        config con = new config();
        String sql = "SELECT id, name, event_date, location, description, status FROM tbl_events ORDER BY event_date";
        con.displayData(sql, eventsTable);
    }

    private void clearFields() {
        nameField.setText("");
        dateField.setText("");
        locationField.setText("");
        descriptionField.setText("");
        statusCombo.setSelectedIndex(0);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        nameField = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        dateField = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        locationField = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        descriptionField = new javax.swing.JTextArea();
        jLabel6 = new javax.swing.JLabel();
        statusCombo = new javax.swing.JComboBox<>();
        createBtn = new javax.swing.JButton();
        updateBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        eventsTable = new javax.swing.JTable();
        backBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(102, 102, 102));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Arial Black", 1, 24));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("EVENT MANAGEMENT");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 10, 400, 40));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 900, 60));

        jPanel3.setBackground(new java.awt.Color(240, 240, 240));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("Event Details"));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Arial", 1, 12));
        jLabel2.setText("Name:");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 100, 25));

        nameField.setFont(new java.awt.Font("Arial", 0, 12));
        jPanel3.add(nameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 30, 260, 25));

        jLabel3.setFont(new java.awt.Font("Arial", 1, 12));
        jLabel3.setText("Date (YYYY-MM-DD):");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 130, 25));

        dateField.setFont(new java.awt.Font("Arial", 0, 12));
        jPanel3.add(dateField, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 70, 230, 25));

        jLabel4.setFont(new java.awt.Font("Arial", 1, 12));
        jLabel4.setText("Location:");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, 100, 25));

        locationField.setFont(new java.awt.Font("Arial", 0, 12));
        jPanel3.add(locationField, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 110, 260, 25));

        jLabel5.setFont(new java.awt.Font("Arial", 1, 12));
        jLabel5.setText("Description:");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 100, 25));

        descriptionField.setColumns(20);
        descriptionField.setRows(4);
        descriptionField.setFont(new java.awt.Font("Arial", 0, 12));
        jScrollPane2.setViewportView(descriptionField);
        jPanel3.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 150, 260, 70));

        jLabel6.setFont(new java.awt.Font("Arial", 1, 12));
        jLabel6.setText("Status:");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 100, 25));

        statusCombo.setFont(new java.awt.Font("Arial", 0, 12));
        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Upcoming", "Ongoing", "Completed", "Cancelled" }));
        jPanel3.add(statusCombo, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 230, 260, 25));

        createBtn.setFont(new java.awt.Font("Arial", 1, 12));
        createBtn.setText("CREATE");
        createBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                createBtnActionPerformed(evt);
            }
        });
        jPanel3.add(createBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 80, 30));

        updateBtn.setFont(new java.awt.Font("Arial", 1, 12));
        updateBtn.setText("UPDATE");
        updateBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateBtnActionPerformed(evt);
            }
        });
        jPanel3.add(updateBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 270, 80, 30));

        deleteBtn.setFont(new java.awt.Font("Arial", 1, 12));
        deleteBtn.setText("DELETE");
        deleteBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteBtnActionPerformed(evt);
            }
        });
        jPanel3.add(deleteBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 270, 80, 30));

        clearBtn.setFont(new java.awt.Font("Arial", 1, 12));
        clearBtn.setText("CLEAR");
        clearBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearBtnActionPerformed(evt);
            }
        });
        jPanel3.add(clearBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 270, 80, 30));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 420, 320));

        eventsTable.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null, null, null, null},
                        {null, null, null, null, null, null},
                        {null, null, null, null, null, null},
                        {null, null, null, null, null, null}
                },
                new String [] {
                        "ID", "Name", "Date", "Location", "Description", "Status"
                }
        ));
        eventsTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                eventsTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(eventsTable);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 80, 420, 260));

        backBtn.setFont(new java.awt.Font("Arial", 1, 12));
        backBtn.setText("BACK TO DASHBOARD");
        backBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backBtnActionPerformed(evt);
            }
        });
        jPanel1.add(backBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 350, 190, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 420, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }

    private void createBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (nameField.getText().isEmpty() || dateField.getText().isEmpty() || locationField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name, Date, and Location are required!");
            return;
        }

        config con = new config();
        String sql = "INSERT INTO tbl_events (name, event_date, location, description, status) VALUES (?, ?, ?, ?, ?)";
        con.addRecord(sql, nameField.getText(), dateField.getText(), locationField.getText(),
                descriptionField.getText(), statusCombo.getSelectedItem().toString());

        JOptionPane.showMessageDialog(this, "Event created successfully!");
        clearFields();
        displayEvents();
    }

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {
        int selectedRow = eventsTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select an event to update!");
            return;
        }

        int id = Integer.parseInt(eventsTable.getValueAt(selectedRow, 0).toString());
        config con = new config();
        String sql = "UPDATE tbl_events SET name = ?, event_date = ?, location = ?, description = ?, status = ? WHERE id = ?";
        con.updateRecord(sql, nameField.getText(), dateField.getText(), locationField.getText(),
                descriptionField.getText(), statusCombo.getSelectedItem().toString(), id);

        JOptionPane.showMessageDialog(this, "Event updated successfully!");
        clearFields();
        displayEvents();
    }

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {
        int selectedRow = eventsTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select an event to delete!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this event?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(eventsTable.getValueAt(selectedRow, 0).toString());
            config con = new config();
            String sql = "DELETE FROM tbl_events WHERE id = ?";
            con.deleteRecord(sql, id);

            JOptionPane.showMessageDialog(this, "Event deleted successfully!");
            clearFields();
            displayEvents();
        }
    }

    private void clearBtnActionPerformed(java.awt.event.ActionEvent evt) {
        clearFields();
    }

    private void eventsTableMouseClicked(java.awt.event.MouseEvent evt) {
        int selectedRow = eventsTable.getSelectedRow();
        if (selectedRow >= 0) {
            nameField.setText(eventsTable.getValueAt(selectedRow, 1).toString());
            dateField.setText(eventsTable.getValueAt(selectedRow, 2).toString());
            locationField.setText(eventsTable.getValueAt(selectedRow, 3).toString());
            descriptionField.setText(eventsTable.getValueAt(selectedRow, 4).toString());
            statusCombo.setSelectedItem(eventsTable.getValueAt(selectedRow, 5).toString());
        }
    }

    private void backBtnActionPerformed(java.awt.event.ActionEvent evt) {
        ADMINDASHBOARD admin = new ADMINDASHBOARD();
        admin.setVisible(true);
        this.dispose();
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new EventManagement().setVisible(true);
            }
        });
    }

    private javax.swing.JButton backBtn;
    private javax.swing.JButton clearBtn;
    private javax.swing.JButton createBtn;
    private javax.swing.JTextField dateField;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JTextArea descriptionField;
    private javax.swing.JTable eventsTable;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField locationField;
    private javax.swing.JTextField nameField;
    private javax.swing.JComboBox<String> statusCombo;
    private javax.swing.JButton updateBtn;
}

