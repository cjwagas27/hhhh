package main;

import config.config;
import javax.swing.*;

public class ViewEvents extends javax.swing.JFrame {

    public ViewEvents() {
        initComponents();
        displayEvents();
    }

    private void displayEvents() {
        config con = new config();
        String sql = "SELECT id, name, event_date, location, status FROM tbl_events ORDER BY event_date";
        con.displayData(sql, eventsTable);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        eventsTable = new javax.swing.JTable();
        backBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        eventsTable.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null, null, null},
                        {null, null, null, null, null},
                        {null, null, null, null, null},
                        {null, null, null, null, null}
                },
                new String [] {
                        "ID", "Name", "Date", "Location", "Status"
                }
        ) {
            // make cells non-editable
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        eventsTable.setRowSelectionAllowed(false);
        eventsTable.setColumnSelectionAllowed(false);
        eventsTable.setCellSelectionEnabled(false);
        jScrollPane1.setViewportView(eventsTable);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 860, 380));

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

    // Variables declaration
    private javax.swing.JButton backBtn;
    private javax.swing.JTable eventsTable;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration
}
