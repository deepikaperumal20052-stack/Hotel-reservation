package com.mycompany.hotelreservation;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Home extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Home.class.getName());

    public Home() {
        initComponents();
        loadTable();
    }

    // ================= DATABASE CONNECTION =================
    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/HOTEL",
                "root",
                ""
        );
    }

    // ================= LOAD TABLE =================
    private void loadTable() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM rooms")) {

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("room_number"),
                    rs.getString("room_type"),
                    rs.getFloat("price_per_night"),
                    rs.getString("status")
                };
                model.addRow(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to load table: " + e.getMessage());
        }
    }

    // ================= INSERT =================
    private void addActionPerformed(java.awt.event.ActionEvent evt) {

        if (number.getText().trim().isEmpty() ||
            type.getText().trim().isEmpty() ||
            price.getText().trim().isEmpty() ||
            status.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        try {
            int num = Integer.parseInt(number.getText().trim());
            String ty = type.getText().trim();
            float pr = Float.parseFloat(price.getText().trim());
            String st = status.getText().trim();

            Connection con = getConnection();
            String sql = "INSERT INTO rooms (room_number, room_type, price_per_night, status) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, num);
            ps.setString(2, ty);
            ps.setFloat(3, pr);
            ps.setString(4, st);

            ps.executeUpdate();
            ps.close();
            con.close();

            clearFields();

            JOptionPane.showMessageDialog(this, "Room Inserted Successfully");
            loadTable();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Room number and price must be valid numbers");
        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, "Room number already exists!");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Insert Error: " + e.getMessage());
        }
    }

    // ================= UPDATE =================
    private void updateActionPerformed(java.awt.event.ActionEvent evt) {

        if (number.getText().trim().isEmpty() ||
            type.getText().trim().isEmpty() ||
            price.getText().trim().isEmpty() ||
            status.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please select a row or fill all fields before updating");
            return;
        }

        try {
            int num = Integer.parseInt(number.getText().trim());
            String ty = type.getText().trim();
            float pr = Float.parseFloat(price.getText().trim());
            String st = status.getText().trim();

            Connection con = getConnection();
            String sql = "UPDATE rooms SET room_type=?, price_per_night=?, status=? WHERE room_number=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, ty);
            ps.setFloat(2, pr);
            ps.setString(3, st);
            ps.setInt(4, num);

            int rows = ps.executeUpdate();

            ps.close();
            con.close();

            if (rows == 0) {
                JOptionPane.showMessageDialog(this, "Room number not found!");
            } else {
                JOptionPane.showMessageDialog(this, "Room Updated Successfully");
            }

            clearFields();
            loadTable();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Room number and price must be valid numbers");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Update Error: " + e.getMessage());
        }
    }

    // ================= DELETE =================
    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {

        int row = jTable1.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a row first");
            return;
        }

        int roomNo = Integer.parseInt(jTable1.getValueAt(row, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this room?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            Connection con = getConnection();
            String sql = "DELETE FROM rooms WHERE room_number=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, roomNo);
            ps.executeUpdate();

            ps.close();
            con.close();

            JOptionPane.showMessageDialog(this, "Room Deleted");
            clearFields();
            loadTable();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Delete Error: " + e.getMessage());
        }
    }

    // ================= EDIT =================
    private void editActionPerformed(java.awt.event.ActionEvent evt) {

        int row = jTable1.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a row first");
            return;
        }

        number.setText(jTable1.getValueAt(row, 0).toString());
        type.setText(jTable1.getValueAt(row, 1).toString());
        price.setText(jTable1.getValueAt(row, 2).toString());
        status.setText(jTable1.getValueAt(row, 3).toString());
    }

    // ================= SHOW =================
    private void showActionPerformed(java.awt.event.ActionEvent evt) {
        loadTable();
    }

    private void clearFields() {
        number.setText("");
        type.setText("");
        price.setText("");
        status.setText("");
    }

    // ================= GUI CODE =================
    private void initComponents() {
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        number = new javax.swing.JTextField();
        type = new javax.swing.JTextField();
        price = new javax.swing.JTextField();
        status = new javax.swing.JTextField();
        add = new javax.swing.JButton();
        update = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        edit = new javax.swing.JButton();
        show = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "ROOM NUMBER", "ROOM TYPE", "PRICE", "STATUS" }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24));
        jLabel1.setText("HOTEL RESERVATION");

        jLabel2.setText("Enter room number:");
        jLabel3.setText("Enter room type:");
        jLabel5.setText("Enter price:");
        jLabel6.setText("Enter status:");

        add.setText("Insert");
        add.addActionListener(this::addActionPerformed);

        update.setText("Update");
        update.addActionListener(this::updateActionPerformed);

        delete.setText("Delete");
        delete.addActionListener(this::deleteActionPerformed);

        edit.setText("Edit");
        edit.addActionListener(this::editActionPerformed);

        show.setText("List All");
        show.addActionListener(this::showActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(number)
                            .addComponent(type)
                            .addComponent(price)
                            .addComponent(status, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(add)
                        .addGap(18, 18, 18)
                        .addComponent(update)
                        .addGap(18, 18, 18)
                        .addComponent(delete)
                        .addGap(18, 18, 18)
                        .addComponent(edit)
                        .addGap(18, 18, 18)
                        .addComponent(show)))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(number, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(type, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(price, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(status, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(add)
                    .addComponent(update)
                    .addComponent(delete)
                    .addComponent(edit)
                    .addComponent(show))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }

    // ================= VARIABLES =================
    private javax.swing.JButton add;
    private javax.swing.JButton delete;
    private javax.swing.JButton edit;
    private javax.swing.JButton show;
    private javax.swing.JButton update;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField number;
    private javax.swing.JTextField price;
    private javax.swing.JTextField status;
    private javax.swing.JTextField type;

    // ================= MAIN =================
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new Home().setVisible(true));
    }
}
