package main;

import config.config;
import config.Session;
import javax.swing.*;

public class MasterlistOrder extends javax.swing.JFrame {

    public MasterlistOrder() {
        initComponents();
        displayMasterlist();
    }

    private void displayMasterlist() {
        config con = new config();
        String sql = "SELECT id, name, type, description FROM tbl_masterlist ORDER BY name";
        con.displayData(sql, masterlistTable);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        masterlistTable = new javax.swing.JTable();
        orderBtn = new javax.swing.JButton();
        backBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(102, 102, 102));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Arial Black", 1, 24));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("ORDER ITEMS");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 10, 300, 40));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 900, 60));

        masterlistTable.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null, null},
                        {null, null, null, null},
                        {null, null, null, null},
                        {null, null, null, null}
                },
                new String [] {
                        "ID", "Item Name", "Type", "Description"
                }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        masterlistTable.setRowSelectionAllowed(true);
        jScrollPane1.setViewportView(masterlistTable);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 860, 350));

        orderBtn.setFont(new java.awt.Font("Arial", 1, 12));
        orderBtn.setText("SCHEDULE THIS ITEM");
        orderBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orderBtnActionPerformed(evt);
            }
        });
        jPanel1.add(orderBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 390, 180, 30));

        backBtn.setFont(new java.awt.Font("Arial", 1, 12));
        backBtn.setText("BACK");
        backBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backBtnActionPerformed(evt);
            }
        });
        jPanel1.add(backBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 390, 90, 30));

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

    private void orderBtnActionPerformed(java.awt.event.ActionEvent evt) {
        int row = masterlistTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select an item to schedule.");
            return;
        }

        String itemId = masterlistTable.getValueAt(row, 0).toString();
        String itemName = masterlistTable.getValueAt(row, 1).toString();
        String email = Session.getUsername();

        if (email == null) {
            JOptionPane.showMessageDialog(this, "Session expired. Please log in again.");
            return;
        }

        // Open payment/scheduling dialog
        String quantity = JOptionPane.showInputDialog(this, "Enter quantity for " + itemName + ":");
        if (quantity == null || quantity.trim().isEmpty()) {
            return;
        }

        try {
            int qty = Integer.parseInt(quantity);
            if (qty <= 0) {
                JOptionPane.showMessageDialog(this, "Quantity must be greater than 0.");
                return;
            }

            // Insert into orders table
            config con = new config();
            String sql = "INSERT INTO tbl_orders (masterlist_id, user_email, quantity, order_date, status) VALUES (?, ?, ?, datetime('now'), ?)";
            con.addRecord(sql, itemId, email, qty, "Pending");

            JOptionPane.showMessageDialog(this, "Item scheduled successfully! Waiting for payment.");
            displayMasterlist();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number.");
        }
    }

    private void backBtnActionPerformed(java.awt.event.ActionEvent evt) {
        new UserDashboard().setVisible(true);
        this.dispose();
    }

    // Variables declaration
    private javax.swing.JButton backBtn;
    private javax.swing.JButton orderBtn;
    private javax.swing.JTable masterlistTable;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration
}
