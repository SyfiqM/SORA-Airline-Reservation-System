/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package bandara;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import koneksi.koneksi;

public class bandara extends javax.swing.JFrame {
    
/**
 *
 * @author nofal
 */

    public bandara() {
        setTitle("Manajemen Armada SORA - Bandara");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 650);
        getContentPane().setBackground(new Color(245, 240, 230));
        
        initComponents();
        applyModernStyle();
        loadData();
        setLocationRelativeTo(null);
    }
    
    private void applyModernStyle() {
    // Fungsi ini mengubah desain kaku bawaan Java menjadi desain modern melengkung

    // 1. Membuat sudut kotak isian teks menjadi melengkung
    txtCari.putClientProperty("JComponent.roundRect", true);
    txtIDBandara.putClientProperty("JComponent.roundRect", true);
    txtKodeIata.putClientProperty("JComponent.roundRect", true);
    txtNamaBandara.putClientProperty("JComponent.roundRect", true);
    txtKota.putClientProperty("JComponent.roundRect", true);

    // 2. Membuat sudut tombol menjadi melengkung
    btnCari.putClientProperty("JButton.buttonType", "roundRect");
    btnUbah.putClientProperty("JButton.buttonType", "roundRect");
    btnHapus.putClientProperty("JButton.buttonType", "roundRect");
    btnBatal.putClientProperty("JButton.buttonType", "roundRect");
    btnSimpan.putClientProperty("JButton.buttonType", "roundRect");

    // Memberi warna khusus untuk setiap tombol agar fungsinya mudah dikenali
    btnSimpan.setBackground(new Color(33, 115, 211)); 
    btnSimpan.setForeground(Color.WHITE);
    
    btnUbah.setBackground(new Color(230, 162, 44));   
    btnUbah.setForeground(Color.WHITE);
    
    btnHapus.setBackground(new Color(219, 68, 85));   
    btnHapus.setForeground(Color.WHITE);
    
    btnBatal.setBackground(new Color(108, 117, 125)); 
    btnBatal.setForeground(Color.WHITE);

    // 3. Membuat panel latar belakang form menjadi putih dan melengkung
    jPanel1.setOpaque(false);
    jPanel1.putClientProperty("FlatLaf.style", "arc: 30; background: #FFFFFF");

    jPanel2.setOpaque(false);
    jPanel2.putClientProperty("FlatLaf.style", "arc: 30; background: #FFFFFF");

    jScrollPane1.setOpaque(false);
    jScrollPane1.getViewport().setOpaque(false);
    jScrollPane1.setBackground(Color.WHITE);
    jScrollPane1.getViewport().setBackground(Color.WHITE);
    jScrollPane1.setBorder(new com.formdev.flatlaf.ui.FlatLineBorder(
        new java.awt.Insets(1, 1, 1, 1), new java.awt.Color(210, 210, 210), 1, 15
    ));

    // 4. Membersihkan garis tabel dan merapikan jarak antar baris data
    tableBandara.setBackground(Color.WHITE);
    tableBandara.setOpaque(true);
    tableBandara.setRowHeight(35);
    tableBandara.setShowHorizontalLines(false);
    tableBandara.setShowVerticalLines(false);

    DefaultTableModel model = (DefaultTableModel) tableBandara.getModel();
    model.setRowCount(0);

    RoundedCellRenderer rendererBulat = new RoundedCellRenderer();
    for (int i = 0; i < tableBandara.getColumnCount(); i++) {
        tableBandara.getColumnModel().getColumn(i).setCellRenderer(rendererBulat);
    }

    javax.swing.table.JTableHeader header = tableBandara.getTableHeader();
    header.setBackground(new Color(245, 235, 215));
    header.setFont(new Font("SansSerif", Font.BOLD, 12));
    header.setPreferredSize(new java.awt.Dimension(0, 50));

    generateIDBandara(); 
}
    
    private void generateIDBandara() {
    // Fungsi ini membuat ID secara otomatis
    // Sistem mencari angka ID terbesar di database lalu menambahkannya dengan angka 1
    try {
        java.sql.Connection conn = koneksi.koneksiDB();
        java.sql.Statement stat = conn.createStatement();
        String sql = "SELECT MAX(id_bandara) AS max_id FROM bandara";
        java.sql.ResultSet res = stat.executeQuery(sql);
        
        if (res.next()) {
            int idTerbesar = res.getInt("max_id");
            txtIDBandara.setText(String.valueOf(idTerbesar + 1));
        } else {
            txtIDBandara.setText("1"); 
        }
    } catch (Exception e) {

    }
}
    
    private void sesuaikanLebarKolom(javax.swing.JTable table) {
        javax.swing.table.TableColumnModel columnModel = table.getColumnModel();
        int totalLebar = 0;

        for (int column = 0; column < table.getColumnCount(); column++) {
            int lebarMaksimal = 50; 

            javax.swing.table.TableCellRenderer headerRenderer = table.getTableHeader().getDefaultRenderer();
            java.awt.Component headerComp = headerRenderer.getTableCellRendererComponent(
                    table, columnModel.getColumn(column).getHeaderValue(), false, false, 0, column);
            lebarMaksimal = Math.max(lebarMaksimal, headerComp.getPreferredSize().width + 20);

            for (int row = 0; row < table.getRowCount(); row++) {
                javax.swing.table.TableCellRenderer cellRenderer = table.getCellRenderer(row, column);
                java.awt.Component cellComp = table.prepareRenderer(cellRenderer, row, column);
                lebarMaksimal = Math.max(cellComp.getPreferredSize().width + 20, lebarMaksimal);
            }

            columnModel.getColumn(column).setPreferredWidth(lebarMaksimal);
            
            totalLebar += lebarMaksimal;
        }

        if (table.getParent() != null && totalLebar < table.getParent().getWidth()) {
            
            table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        } else {

            table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        }
    }
    
    private void loadData() {
        // Fungsi ini menarik semua data dari tabel bandara di database
        // Data tersebut lalu dimasukkan satu per satu ke dalam tabel aplikasi
        DefaultTableModel model = (DefaultTableModel) tableBandara.getModel();
        model.setRowCount(0);
        
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            String sql = "SELECT * FROM bandara";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getString("id_bandara"),
                    res.getString("kode_iata"),
                    res.getString("nama_bandara"),
                    res.getString("kota")
                });
            }
            generateIDBandara();
            sesuaikanLebarKolom(tableBandara);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mengambil data: " + e.getMessage());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = jPanel3 = new javax.swing.JPanel() {
            java.awt.Image img = new javax.swing.ImageIcon(getClass().getResource("/images/bg.png")).getImage();
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                super.paintComponent(g);
                if (img != null) {
                    g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };

        // Code of sub-components - not shown here

        // Layout setup code - not shown here

        // Code adding the component to the parent container - not shown here;
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableBandara = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtIDBandara = new javax.swing.JTextField();
        txtKodeIata = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtNamaBandara = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtKota = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistem Manajemen Bandara v1.0");

        jPanel1.setBackground(java.awt.Color.white);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setText("Data Bandara");

        btnCari.setBackground(new java.awt.Color(0, 97, 255));
        btnCari.setForeground(new java.awt.Color(255, 255, 255));
        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        tableBandara.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID Bandara", "Kode IATA", "Nama Bandara", "Kota"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tableBandara.getTableHeader().setReorderingAllowed(false);
        tableBandara.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableBandaraMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableBandara);
        if (tableBandara.getColumnModel().getColumnCount() > 0) {
            tableBandara.getColumnModel().getColumn(0).setResizable(false);
            tableBandara.getColumnModel().getColumn(1).setResizable(false);
            tableBandara.getColumnModel().getColumn(2).setResizable(false);
            tableBandara.getColumnModel().getColumn(3).setResizable(false);
        }

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 358, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel1))
                        .addGap(0, 22, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnCari, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE)
                    .addComponent(txtCari))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 301, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel2.setBackground(java.awt.Color.white);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Form Bandara");

        jLabel3.setText("ID Bandara");

        txtIDBandara.setEditable(false);
        txtIDBandara.setBackground(new java.awt.Color(204, 204, 204));
        txtIDBandara.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIDBandaraActionPerformed(evt);
            }
        });

        jLabel4.setText("Kode IATA");

        jLabel5.setText("Nama Bandara");

        jLabel6.setText("Kota");

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnBatal.setText("Batal");
        btnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBatalActionPerformed(evt);
            }
        });

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(txtKodeIata)
                    .addComponent(txtNamaBandara, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtKota, javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addComponent(jLabel2))
                    .addComponent(txtIDBandara, javax.swing.GroupLayout.Alignment.LEADING))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        jPanel2Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btnBatal, btnHapus, btnUbah});

        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtIDBandara, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtKodeIata, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNamaBandara, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtKota, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addGap(28, 28, 28)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus)
                    .addComponent(btnBatal))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel2Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btnBatal, btnHapus, btnUbah});

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setText("Manajemen Armada SORA - Bandara");

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/arrow.png"))); // NOI18N
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel7)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(22, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(34, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtIDBandaraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIDBandaraActionPerformed

    }//GEN-LAST:event_txtIDBandaraActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
    String kodeIata = txtKodeIata.getText().trim();
    
    // Kode ini mengecek apakah ada input yang kosong sebelum menyimpan data
    if (kodeIata.isEmpty() || 
        txtNamaBandara.getText().trim().isEmpty() || 
        txtKota.getText().trim().isEmpty()) {
        
        javax.swing.JOptionPane.showMessageDialog(this, "Mohon lengkapi semua data terlebih dahulu!", "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
        return; 
    }

    // Kode ini memastikan format Kode IATA valid sesuai aturan bandara (3 huruf)
    if (kodeIata.length() != 3) {
        javax.swing.JOptionPane.showMessageDialog(this, "Kode IATA harus tepat 3 karakter (contoh: CGK, DPS)!", "Format Tidak Valid", javax.swing.JOptionPane.WARNING_MESSAGE);
        return; 
    }
    
    kodeIata = kodeIata.toUpperCase();

    try {
        java.sql.Connection conn = koneksi.koneksiDB();
        
        // Memasukkan data baru ke database
        String sql = "INSERT INTO bandara (kode_iata, nama_bandara, kota, id_bandara) VALUES (?, ?, ?, ?)";
        java.sql.PreparedStatement pst = conn.prepareStatement(sql);
        
        pst.setString(1, kodeIata); 
        pst.setString(2, txtNamaBandara.getText());
        pst.setString(3, txtKota.getText());
        pst.setInt(4, Integer.parseInt(txtIDBandara.getText()));
        
        pst.execute();
        
        javax.swing.JOptionPane.showMessageDialog(this, "Sukses menyimpan data bandara baru!");
        
        loadData();
        generateIDBandara();
        clearForm();
        
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + e.getMessage());
    }
        
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed

        generateIDBandara();
        clearForm();
    }//GEN-LAST:event_btnBatalActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
    // Fungsi ini menangani proses penghapusan data
    int barisTerpilih = tableBandara.getSelectedRow();
    
    if (barisTerpilih >= 0) {
        int konfirmasi = javax.swing.JOptionPane.showConfirmDialog(this, 
            "Apakah Anda yakin ingin menghapus data bandara ini?", 
            "Konfirmasi Hapus", 
            javax.swing.JOptionPane.YES_NO_OPTION);
            
        if (konfirmasi == javax.swing.JOptionPane.YES_OPTION) {
            try {
                java.sql.Connection conn = koneksi.koneksiDB();
                String id = tableBandara.getValueAt(barisTerpilih, 0).toString();
                String sql = "DELETE FROM bandara WHERE id_bandara = ?";
                java.sql.PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, id);
                pst.execute();
                
                javax.swing.JOptionPane.showMessageDialog(this, "Data bandara berhasil dihapus");
                loadData();
                generateIDBandara();
                clearForm();
                
            } catch (java.sql.SQLIntegrityConstraintViolationException e) {
                // Pesan ini muncul jika kamu mencoba menghapus bandara yang sudah punya jadwal penerbangan
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "Data bandara tidak dapat dihapus karena masih digunakan pada data Jadwal Penerbangan.\n" +
                    "Silakan hapus atau ubah jadwal penerbangan yang terkait dengan bandara ini terlebih dahulu.", 
                    "Gagal Menghapus (Data Berelasi)", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
                    
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "Gagal menghapus: " + e.getMessage(), 
                    "Error Sistem", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, "Pilih baris data terlebih dahulu.");
    }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void tableBandaraMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableBandaraMouseClicked
      // Fungsi ini mendeteksi klik pada tabel dan memindahkan datanya ke kotak form pengisian
       int barisTerpilih = tableBandara.getSelectedRow();
        
        if (barisTerpilih >= 0) {
            txtIDBandara.setText(tableBandara.getValueAt(barisTerpilih, 0).toString());
            txtKodeIata.setText(tableBandara.getValueAt(barisTerpilih, 1).toString());
            txtNamaBandara.setText(tableBandara.getValueAt(barisTerpilih, 2).toString());
            txtKota.setText(tableBandara.getValueAt(barisTerpilih, 3).toString());
        }
        
    }//GEN-LAST:event_tableBandaraMouseClicked

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed

// Menyiapkan teks pencarian untuk mencari data yang mirip dengan input kamu
       String kataKunci = "%" + txtCari.getText() + "%";
        DefaultTableModel model = (DefaultTableModel) tableBandara.getModel();
        model.setRowCount(0);

        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            
            String sql = "SELECT * FROM bandara WHERE id_bandara LIKE ? OR kode_iata LIKE ? OR nama_bandara LIKE ? OR kota LIKE ?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, kataKunci);
            pst.setString(2, kataKunci);
            pst.setString(3, kataKunci);
            pst.setString(4, kataKunci);
            
            java.sql.ResultSet res = pst.executeQuery();
            
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getString("id_bandara"),
                    res.getString("kode_iata"),
                    res.getString("nama_bandara"),
                    res.getString("kota")
                });
            }
            sesuaikanLebarKolom(tableBandara);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mencari data: " + e.getMessage());
        }
        
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
    String kodeIata = txtKodeIata.getText().trim();
    
    if (kodeIata.isEmpty() || 
        txtNamaBandara.getText().trim().isEmpty() || 
        txtKota.getText().trim().isEmpty()) {
        
        javax.swing.JOptionPane.showMessageDialog(this, "Mohon lengkapi semua data sebelum diubah!", "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
        return; 
    }

    if (kodeIata.length() != 3) {
        javax.swing.JOptionPane.showMessageDialog(this, "Kode IATA harus tepat 3 karakter (contoh: CGK, DPS)!", "Format Tidak Valid", javax.swing.JOptionPane.WARNING_MESSAGE);
        return; 
    }
    
    kodeIata = kodeIata.toUpperCase();

    try {
        java.sql.Connection conn = koneksi.koneksiDB();
        
        String sql = "UPDATE bandara SET kode_iata = ?, nama_bandara = ?, kota = ? WHERE id_bandara = ?";
        java.sql.PreparedStatement pst = conn.prepareStatement(sql);
        
        pst.setString(1, kodeIata);
        pst.setString(2, txtNamaBandara.getText());
        pst.setString(3, txtKota.getText());
        pst.setInt(4, Integer.parseInt(txtIDBandara.getText()));
        
        pst.execute();
        
        javax.swing.JOptionPane.showMessageDialog(this, "Data bandara berhasil diubah!");
        
        loadData();
        generateIDBandara();
        clearForm();
        
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage(), "Error Sistem", javax.swing.JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
// Kode khusus untuk tombol kembali agar tidak terjadi aplikasi tertutup paksa
        try {
    // Membaca jabatan pengguna yang sedang login saat ini
    String peran = login.usersession.getRole();
    
    // Mencegah kasir masuk ke dashboard admin
    if ("Administrator".equalsIgnoreCase(peran)) {
        new dashboard.dashboard_admin().setVisible(true);
    } else {
        new dashboard.dashboard_kasir().setVisible(true);
    }
    
    this.dispose();
    
} catch (Exception e) {
    // Otomatis diarahkan ke halaman login jika memori jabatan terputus
    new login.login().setVisible(true);
    this.dispose();
}
    
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    
  
    private void clearForm() {
        txtKodeIata.setText("");
        txtNamaBandara.setText("");
        txtKota.setText("");
    }
    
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
            java.util.logging.Logger.getLogger(bandara.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(bandara.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(bandara.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(bandara.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> {
             new bandara().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableBandara;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtIDBandara;
    private javax.swing.JTextField txtKodeIata;
    private javax.swing.JTextField txtKota;
    private javax.swing.JTextField txtNamaBandara;
    // End of variables declaration//GEN-END:variables
class RoundedCellRenderer extends javax.swing.table.DefaultTableCellRenderer {
        private boolean isRowSelected = false; 

        public RoundedCellRenderer() {
            setOpaque(false);
            setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        }

        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            this.isRowSelected = isSelected; 
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            setBorder(noFocusBorder); 
            if (isSelected) {
                setForeground(Color.WHITE); 
            } else {
                setForeground(Color.DARK_GRAY); 
            }
            return this;
        }

        @Override
        protected void paintComponent(java.awt.Graphics g) {
            java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
            g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
            if (isRowSelected) {
                g2.setColor(new java.awt.Color(102, 204, 255)); 
            } else {
                g2.setColor(new java.awt.Color(225, 240, 255));
            }
            g2.fillRoundRect(4, 4, getWidth() - 8, getHeight() - 8, 12, 12);
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
