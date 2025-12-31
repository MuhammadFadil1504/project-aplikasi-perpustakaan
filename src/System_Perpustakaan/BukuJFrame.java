/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package System_Perpustakaan;

/**
 *
 * @author Hype
 */
import java.sql.*;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
public class BukuJFrame extends javax.swing.JFrame {

    private String root;

    /**
     * Creates new form StudentFrame
     */
    public BukuJFrame() {
        initComponents();
        conn = Connect();
        DataBuku();

    }
    
    Connection conn;
    PreparedStatement pst;
    
   public Connection Connect(){
       Connection conn = null;
    try {
        String url = "jdbc:mysql://localhost:3306/db_perpustakaan";
        String user = "root";
        String pass = "";
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection(url, user, pass);
    } catch (Exception e) {
        e.printStackTrace();
    }
    return conn;   
}
   private void DataBuku() {
         try {
           pst = conn.prepareStatement("SELECT * FROM tb_buku");
            ResultSet Rs = pst.executeQuery();
            
            DefaultTableModel DFG = (DefaultTableModel)jTable1.getModel(); 
            DFG.setRowCount(0);
             
            while(Rs.next()){
                Vector v2 = new Vector();
                v2.add(Rs.getString("id_buku"));
                v2.add(Rs.getString("nama_buku"));
                v2.add(Rs.getString("author"));
                v2.add(Rs.getString("publisher"));
                DFG.addRow(v2);
            }
          
        } catch (SQLException ex) {
            Logger.getLogger(BukuJFrame.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error saat mengambil data: " + ex.getMessage());
        }
    
   }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuItem1 = new javax.swing.JMenuItem();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        jMenuItem1.setText("jMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(255, 51, 51));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Buku");

        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton4.setText("x");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(159, 159, 159)
                .addComponent(jButton4)
                .addGap(16, 16, 16))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton4)
                    .addComponent(jLabel1))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID Buku", "Nama Buku", "Author", "Publisher"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("ID Buku");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Nama Buku");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Author");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("publisher");

        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jTextField2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });

        jTextField3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jTextField4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jButton1.setBackground(new java.awt.Color(255, 255, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton1.setText("INSERT");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(255, 255, 0));
        jButton2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton2.setText("UPDATE");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(255, 255, 0));
        jButton3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton3.setText("DELETE");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(255, 255, 0));
        jButton5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton5.setText("PREVIEW");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jTextField1, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                            .addComponent(jTextField3, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField4, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField2))
                        .addGap(18, 18, 18)
                        .addComponent(jButton5))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 489, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(15, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(70, 70, 70)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton5))
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton1)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButton2)
                        .addComponent(jButton3)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
     
         if (jTextField1.getText().trim().isEmpty() || 
        jTextField2.getText().trim().isEmpty() || 
        jTextField3.getText().trim().isEmpty() || 
        jTextField4.getText().trim().isEmpty()) {
        
        JOptionPane.showMessageDialog(this, "Semua field harus diisi!", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    try {
        // Cek apakah ID buku sudah ada
        String checkQuery = "SELECT COUNT(*) FROM tb_buku WHERE id_buku = ?";
        PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
        checkStmt.setString(1, jTextField1.getText().trim());
        ResultSet rs = checkStmt.executeQuery();
        
        rs.next();
        if (rs.getInt(1) > 0) {
            JOptionPane.showMessageDialog(this, "ID Buku sudah ada! Gunakan ID yang berbeda.", "Error", JOptionPane.ERROR_MESSAGE);
            jTextField1.requestFocus();
            return;
        }
        
        // Query INSERT
        String insertQuery = "INSERT INTO tb_buku (id_buku, nama_buku, author, publisher) VALUES (?, ?, ?, ?)";
        PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
        
        // Set parameter
        insertStmt.setString(1, jTextField1.getText().trim());
        insertStmt.setString(2, jTextField2.getText().trim());
        insertStmt.setString(3, jTextField3.getText().trim());
        insertStmt.setString(4, jTextField4.getText().trim());
        
        // Execute query
        int result = insertStmt.executeUpdate();
        
        if (result > 0) {
            JOptionPane.showMessageDialog(this, "Data buku berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            DataBuku(); // Refresh tabel
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan data buku!", "Error", JOptionPane.ERROR_MESSAGE);
        }
        
        insertStmt.close();
        checkStmt.close();
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error database: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }

           
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed

            // TODO add your handling code here:
       try {
        // Validasi ID buku tidak boleh kosong
        if (jTextField1.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan diupdate terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Validasi semua field harus diisi
        if (jTextField2.getText().trim().isEmpty() || 
            jTextField3.getText().trim().isEmpty() || 
            jTextField4.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Cek apakah data dengan ID tersebut ada
        String checkQuery = "SELECT COUNT(*) FROM tb_buku WHERE id_buku = ?";
        PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
        checkStmt.setString(1, jTextField1.getText().trim());
        ResultSet rs = checkStmt.executeQuery();
        
        rs.next();
        if (rs.getInt(1) == 0) {
            JOptionPane.showMessageDialog(this, "Data dengan ID tersebut tidak ditemukan!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Konfirmasi sebelum update
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Apakah Anda yakin ingin mengubah data buku ini?", 
            "Konfirmasi Update", 
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            // Query UPDATE yang benar untuk tabel tb_buku
            String sql = "UPDATE tb_buku SET nama_buku=?, author=?, publisher=? WHERE id_buku=?";
            pst = conn.prepareStatement(sql);
            
            // Set parameter sesuai dengan struktur tabel buku
            pst.setString(1, jTextField2.getText().trim()); // nama_buku
            pst.setString(2, jTextField3.getText().trim()); // author
            pst.setString(3, jTextField4.getText().trim()); // publisher
            pst.setString(4, jTextField1.getText().trim()); // id_buku (WHERE clause)
            
            int result = pst.executeUpdate();
            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Data buku berhasil diupdate!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                DataBuku(); // Refresh tabel dengan method yang benar
                
                // Clear form setelah update berhasil
                jTextField1.setText("");
                jTextField2.setText("");
                jTextField3.setText("");
                jTextField4.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Gagal mengupdate data buku!", "Error", JOptionPane.ERROR_MESSAGE);
            }
            pst.close();
        }
        checkStmt.close();
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error database: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed

            // TODO add your handling code here:
            if (jTextField1.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Masukkan ID Buku yang akan dihapus!", "Error", JOptionPane.WARNING_MESSAGE);
        jTextField1.requestFocus();
        return;
    }
    
    try {
        // Cek apakah data dengan ID tersebut ada
        String checkQuery = "SELECT nama_buku FROM tb_buku WHERE id_buku = ?";
        PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
        checkStmt.setString(1, jTextField1.getText().trim());
        ResultSet rs = checkStmt.executeQuery();
        
        if (!rs.next()) {
            JOptionPane.showMessageDialog(this, "Data dengan ID tersebut tidak ditemukan!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String namaBuku = rs.getString("nama_buku");
        
        // Konfirmasi delete
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Yakin ingin menghapus data buku:\n" +
            "ID: " + jTextField1.getText().trim() + "\n" +
            "Nama: " + namaBuku + "\n\n" +
            "Data yang sudah dihapus tidak dapat dikembalikan!", 
            "Konfirmasi Hapus", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        
        // Query DELETE
        String deleteQuery = "DELETE FROM tb_buku WHERE id_buku = ?";
        PreparedStatement deleteStmt = conn.prepareStatement(deleteQuery);
        deleteStmt.setString(1, jTextField1.getText().trim());
        
        // Execute query
        int result = deleteStmt.executeUpdate();
        
        if (result > 0) {
            JOptionPane.showMessageDialog(this, "Data buku berhasil dihapus!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            DataBuku(); // Refresh tabel
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menghapus data buku!", "Error", JOptionPane.ERROR_MESSAGE);
        }
        
        deleteStmt.close();
        checkStmt.close();
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error database: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }

    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
    JFrame previewFrame = new JFrame("Preview Data Buku");
    previewFrame.setSize(800, 600);
    previewFrame.setLocationRelativeTo(this);
    previewFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    
    // Membuat JTable baru untuk preview
    JTable previewTable = new JTable();
    
    // Mengcopy model dari tabel asli
    DefaultTableModel originalModel = (DefaultTableModel) jTable1.getModel();
    DefaultTableModel previewModel = new DefaultTableModel();
    
    // Copy column names
    for (int i = 0; i < originalModel.getColumnCount(); i++) {
        previewModel.addColumn(originalModel.getColumnName(i));
    }
    
    // Copy data rows
    for (int i = 0; i < originalModel.getRowCount(); i++) {
        Vector<Object> rowData = new Vector<>();
        for (int j = 0; j < originalModel.getColumnCount(); j++) {
            rowData.add(originalModel.getValueAt(i, j));
        }
        previewModel.addRow(rowData);
    }
    
    // Set model ke preview table
    previewTable.setModel(previewModel);
    
    // Mengatur tampilan tabel
    previewTable.setFont(new java.awt.Font("Segoe UI", 0, 14));
    previewTable.setRowHeight(25);
    previewTable.getTableHeader().setFont(new java.awt.Font("Segoe UI", 1, 14));
    previewTable.getTableHeader().setBackground(new java.awt.Color(51, 51, 255));
    previewTable.getTableHeader().setForeground(java.awt.Color.WHITE);
    
    // Mengatur lebar kolom sesuai dengan data buku
    if (previewTable.getColumnCount() >= 4) {
        previewTable.getColumnModel().getColumn(0).setPreferredWidth(100); // ID Buku
        previewTable.getColumnModel().getColumn(1).setPreferredWidth(200); // Nama Buku
        previewTable.getColumnModel().getColumn(2).setPreferredWidth(150); // Author
        previewTable.getColumnModel().getColumn(3).setPreferredWidth(150); // Publisher
    }
    
    // Membuat scroll pane
    JScrollPane scrollPane = new JScrollPane(previewTable);
    scrollPane.setBorder(javax.swing.BorderFactory.createTitledBorder(
        javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 255), 2),
        "Data Buku Perpustakaan",
        javax.swing.border.TitledBorder.CENTER,
        javax.swing.border.TitledBorder.TOP,
        new java.awt.Font("Segoe UI", 1, 16),
        new java.awt.Color(51, 51, 255)
    ));
    
    // Membuat panel untuk tombol
    JPanel buttonPanel = new JPanel();
    JButton printButton = new JButton("Print");
    JButton closeButton = new JButton("Close");
    
    printButton.setBackground(new java.awt.Color(255, 255, 0));
    printButton.setFont(new java.awt.Font("Segoe UI", 0, 14));
    closeButton.setBackground(new java.awt.Color(255, 255, 0));
    closeButton.setFont(new java.awt.Font("Segoe UI", 0, 14));
    
    // Action untuk tombol print
    printButton.addActionListener(e -> {
        try {
            // Menambahkan header untuk print
            java.text.MessageFormat header = new java.text.MessageFormat("Data Buku Perpustakaan");
            java.text.MessageFormat footer = new java.text.MessageFormat("Halaman {0}");
            
            previewTable.print(JTable.PrintMode.FIT_WIDTH, header, footer);
            JOptionPane.showMessageDialog(previewFrame, "Data berhasil dicetak!", "Info", JOptionPane.INFORMATION_MESSAGE);
        } catch (java.awt.print.PrinterException ex) {
            JOptionPane.showMessageDialog(previewFrame, "Error saat print: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    });
    
    // Action untuk tombol close
    closeButton.addActionListener(e -> previewFrame.dispose());
    
    buttonPanel.add(printButton);
    buttonPanel.add(closeButton);
    
    // Menambahkan komponen ke frame
    previewFrame.setLayout(new java.awt.BorderLayout());
    previewFrame.add(scrollPane, java.awt.BorderLayout.CENTER);
    previewFrame.add(buttonPanel, java.awt.BorderLayout.SOUTH);
    
    // Menampilkan frame preview
    previewFrame.setVisible(true);
                   
    }//GEN-LAST:event_jButton5ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(BukuJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BukuJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BukuJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BukuJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new BukuJFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    // End of variables declaration//GEN-END:variables
}
