/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package kru;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import koneksi.koneksi;

/**
 *
 * @author syafiq
 */
public class kru extends javax.swing.JFrame {
    
    /**
     * Creates new form kru
     */
    public kru() {
        
        setTitle("Manajemen Armada SORA - Pesawat");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 650);
        getContentPane().setBackground(new Color(245, 240, 230));
        setLocationRelativeTo(null);
        
        initComponents();
        
        applyModernStyle();
        
        loadData();
    }
    
private void applyModernStyle() {
        // Mengubah desain kotak teks dan tombol menjadi melengkung
        txtCari.putClientProperty("JComponent.roundRect", true);
        txtID.putClientProperty("JComponent.roundRect", true);
        txtNama.putClientProperty("JComponent.roundRect", true);
        cbJabatan.putClientProperty("JComponent.roundRect", true);
        txtLisensi.putClientProperty("JComponent.roundRect", true);

        btnCari.putClientProperty("JButton.buttonType", "roundRect");
        btnUbah.putClientProperty("JButton.buttonType", "roundRect");
        btnHapus.putClientProperty("JButton.buttonType", "roundRect");
        btnSimpan.putClientProperty("JButton.buttonType", "roundRect");
        btnBatal.putClientProperty("JButton.buttonType", "roundRect");

        // Memberikan warna khusus pada setiap tombol untuk membedakan fungsinya
        btnSimpan.setBackground(new Color(33, 115, 211));
        btnSimpan.setForeground(Color.WHITE);
        btnBatal.setBackground(new Color(108, 117, 125)); 
        btnBatal.setForeground(Color.WHITE);            
        btnUbah.setBackground(new Color(230, 162, 44));
        btnUbah.setForeground(Color.WHITE);
        btnHapus.setBackground(new Color(219, 68, 85));
        btnHapus.setForeground(Color.WHITE);

        // Menentukan ukuran standar untuk tombol aksi
        Dimension size = new Dimension(100, 30);
        btnUbah.setPreferredSize(size);
        btnHapus.setPreferredSize(size);
        btnBatal.setPreferredSize(size); 

        Dimension size2 = new Dimension(90, 30);
        btnSimpan.setPreferredSize(size2);
        
        // Menghilangkan garis tepi dan latar belakang default pada tabel
        tableKru.setBackground(Color.WHITE);
        tableKru.setOpaque(true);
        jScrollPane1.getViewport().setBackground(Color.WHITE);
        jScrollPane1.setBackground(Color.WHITE);
        tableKru.setRowHeight(35);
        tableKru.setShowHorizontalLines(false);
        tableKru.setShowVerticalLines(false);

        DefaultTableModel model = (DefaultTableModel) tableKru.getModel();
        model.setRowCount(0);

        // Membuat bentuk sel di dalam tabel menjadi kapsul membulat
        RoundedCellRenderer rendererBulat = new RoundedCellRenderer();
        for (int i = 0; i < tableKru.getColumnCount(); i++) {
            tableKru.getColumnModel().getColumn(i).setCellRenderer(rendererBulat);
        }

        // Mengatur gaya font dan warna pada header tabel (judul kolom)
        javax.swing.table.JTableHeader header = tableKru.getTableHeader();
        header.setBackground(new Color(245, 235, 215));
        header.setFont(new Font("SansSerif", Font.BOLD, 12));
        tableKru.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 50));
        
        jScrollPane1.setBorder(new com.formdev.flatlaf.ui.FlatLineBorder(
            new java.awt.Insets(1, 1, 1, 1), new java.awt.Color(210, 210, 210), 1, 15
        ));
        jScrollPane1.setOpaque(false);
        jScrollPane1.getViewport().setOpaque(false);
        
        // Memodifikasi panel latar belakang agar transparan dengan sudut melengkung
        jPanel1.setOpaque(false);
        jPanel1.putClientProperty("FlatLaf.style", "arc: 30; background: #FFFFFF");

        jPanel2.setOpaque(false);
        jPanel2.putClientProperty("FlatLaf.style", "arc: 30; background: #FFFFFF");
        
        generateIDKru(); 
    }
    
    private void sesuaikanLebarKolom(javax.swing.JTable table) {
        // Matikan auto-resize agar tabel bisa memanjang melebihi layar jika teksnya panjang
        table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF); 

        javax.swing.table.TableColumnModel columnModel = table.getColumnModel();

        // Melakukan pengecekan pada setiap kolom secara berurutan
        for (int column = 0; column < table.getColumnCount(); column++) {
            int lebarMaksimal = 50; 

            // Menghitung panjang teks pada Header (Judul Kolom)
            javax.swing.table.TableCellRenderer headerRenderer = table.getTableHeader().getDefaultRenderer();
            java.awt.Component headerComp = headerRenderer.getTableCellRendererComponent(
                    table, columnModel.getColumn(column).getHeaderValue(), false, false, 0, column);
            lebarMaksimal = Math.max(lebarMaksimal, headerComp.getPreferredSize().width + 40);

            // Menghitung panjang teks pada isi data (kolom akan memanjang sesuai nama/teks terpanjang)
            for (int row = 0; row < table.getRowCount(); row++) {
                javax.swing.table.TableCellRenderer cellRenderer = table.getCellRenderer(row, column);
                java.awt.Component cellComp = table.prepareRenderer(cellRenderer, row, column);
                lebarMaksimal = Math.max(cellComp.getPreferredSize().width + 40, lebarMaksimal);
            }

            // Menerapkan lebar maksimal hasil perhitungan ke kolom tabel
            columnModel.getColumn(column).setPreferredWidth(lebarMaksimal);
            columnModel.getColumn(column).setMinWidth(lebarMaksimal);
        }
    }
    
    private void generateIDKru() {
        // Sistem mencari angka ID terbesar di database lalu menambahkannya dengan 1 untuk kru baru
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            String sql = "SELECT MAX(ID_Kru) AS max_id FROM kru";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            if (res.next()) {
                int idTerbesar = res.getInt("max_id");
                txtID.setText(String.valueOf(idTerbesar + 1));
            } else {
                txtID.setText("1"); 
            }
        } catch (Exception e) {
            
        }
    }

    private void loadData() {
        // Mengambil semua data kru dari database dan memasukannya satu per satu ke dalam tabel
        DefaultTableModel model = (DefaultTableModel) tableKru.getModel();
        model.setRowCount(0);
        
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            String sql = "SELECT * FROM kru";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            while (res.next()) {
                model.addRow(new Object[]{
                  res.getString("ID_Kru"),
                  res.getString("Nama"),
                  res.getString("jabatan"),
                  res.getString("Lisensi")
                });
            }
            
            sesuaikanLebarKolom(tableKru);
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

        jPanel3 = new javax.swing.JPanel() {
            java.awt.Image img = new javax.swing.ImageIcon(getClass().getResource("/images/bg.png")).getImage();
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                super.paintComponent(g);
                if (img != null) {
                    g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        txtNama = new javax.swing.JTextField();
        txtLisensi = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();
        cbJabatan = new javax.swing.JComboBox<>();
        btnHapus = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableKru = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Form Kru");

        jLabel3.setText("ID Kru");

        jLabel4.setText("Nama Kru");

        jLabel5.setText("Jabatan");

        jLabel6.setText("Lisensi");

        txtID.setEditable(false);
        txtID.setBackground(new java.awt.Color(204, 204, 204));
        txtID.setMinimumSize(new java.awt.Dimension(64, 28));
        txtID.setPreferredSize(new java.awt.Dimension(64, 28));

        txtNama.setPreferredSize(new java.awt.Dimension(64, 28));

        txtLisensi.setPreferredSize(new java.awt.Dimension(64, 28));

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

        cbJabatan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilot", "Co-Pilot", "Pramugari", "Pramugara", "Teknisi" }));
        cbJabatan.setMinimumSize(new java.awt.Dimension(72, 28));
        cbJabatan.setPreferredSize(new java.awt.Dimension(72, 28));

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnHapus, javax.swing.GroupLayout.DEFAULT_SIZE, 84, Short.MAX_VALUE)
                        .addGap(12, 12, 12)
                        .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtLisensi, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtNama, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtID, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cbJabatan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        jPanel2Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btnBatal, btnHapus, btnUbah});

        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addGap(9, 9, 9)
                .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbJabatan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtLisensi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBatal)
                    .addComponent(btnHapus)
                    .addComponent(btnUbah))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSimpan)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btnBatal, btnHapus, btnSimpan, btnUbah});

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setText("Data Kru");

        txtCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCariActionPerformed(evt);
            }
        });

        btnCari.setBackground(new java.awt.Color(0, 51, 255));
        btnCari.setForeground(new java.awt.Color(255, 255, 255));
        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        tableKru.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID Kru", "Nama Kru", "Jabatan", "Lisensi"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tableKru.setSelectionBackground(new java.awt.Color(102, 204, 255));
        tableKru.getTableHeader().setReorderingAllowed(false);
        tableKru.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableKruMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableKru);
        if (tableKru.getColumnModel().getColumnCount() > 0) {
            tableKru.getColumnModel().getColumn(0).setResizable(false);
            tableKru.getColumnModel().getColumn(1).setResizable(false);
            tableKru.getColumnModel().getColumn(2).setResizable(false);
            tableKru.getColumnModel().getColumn(3).setResizable(false);
        }

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCari))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 441, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 303, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setText("Manajemen Armada SORA-Kru Penerbangan");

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
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel7)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCariActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
// Validasi Form Kosong
        if (txtNama.getText().trim().isEmpty() || 
            txtLisensi.getText().trim().isEmpty() || 
            cbJabatan.getSelectedItem() == null) {
            
            javax.swing.JOptionPane.showMessageDialog(this, "Mohon lengkapi semua data Kru terlebih dahulu!", "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
            return; 
        }

        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            String sql = "INSERT INTO kru (Nama, jabatan, Lisensi, ID_Kru) VALUES (?, ?, ?, ?)";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, txtNama.getText());
            pst.setString(2, cbJabatan.getSelectedItem().toString());
            pst.setString(3, txtLisensi.getText());
            pst.setInt(4, Integer.parseInt(txtID.getText()));
            
            pst.execute();
            javax.swing.JOptionPane.showMessageDialog(this, "Sukses menyimpan data baru!");
            
            loadData();
            generateIDKru();
            txtNama.setText("");
            cbJabatan.setSelectedIndex(0);
            txtLisensi.setText("");
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        // TODO add your handling code here:
    generateIDKru();
    txtNama.setText("");
    cbJabatan.setSelectedIndex(0);
    txtLisensi.setText("");
    }//GEN-LAST:event_btnBatalActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
    int barisTerpilih = tableKru.getSelectedRow();
    if (barisTerpilih >= 0) {
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            String id = tableKru.getValueAt(barisTerpilih, 0).toString();
            String sql = "DELETE FROM kru WHERE id_kru = ?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, id);
            pst.execute();
            
            javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil dihapus");
            loadData();
            generateIDKru();
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal menghapus: " + e.getMessage());
        }
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, "Pilih baris data terlebih dahulu.");
    }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
// Validasi Form Kosong
        if (txtNama.getText().trim().isEmpty() || 
            txtLisensi.getText().trim().isEmpty() || 
            cbJabatan.getSelectedItem() == null) {
            
            javax.swing.JOptionPane.showMessageDialog(this, "Mohon lengkapi semua data sebelum diubah!", "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
            return; 
        }

        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            String sql = "UPDATE kru SET Nama = ?, jabatan = ?, Lisensi = ? WHERE ID_Kru = ?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, txtNama.getText());
            pst.setString(2, cbJabatan.getSelectedItem().toString());
            pst.setString(3, txtLisensi.getText());
            pst.setInt(4, Integer.parseInt(txtID.getText()));
            
            pst.execute();
            javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil diubah!");
           
            loadData();
            generateIDKru();
            txtNama.setText("");
            cbJabatan.setSelectedIndex(0);
            txtLisensi.setText("");
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
String kataKunci = "%" + txtCari.getText() + "%";
    DefaultTableModel model = (DefaultTableModel) tableKru.getModel();
    model.setRowCount(0);

    try {
        java.sql.Connection conn = koneksi.koneksiDB();
        
        String sql = "SELECT * FROM kru WHERE ID_Kru LIKE ? OR Nama LIKE ? OR jabatan LIKE ? OR Lisensi LIKE ?";
        java.sql.PreparedStatement pst = conn.prepareStatement(sql);
        
        pst.setString(1, kataKunci);
        pst.setString(2, kataKunci);
        pst.setString(3, kataKunci);
        pst.setString(4, kataKunci);
        
        java.sql.ResultSet res = pst.executeQuery();
        
        while (res.next()) {
            model.addRow(new Object[]{
                res.getString("ID_Kru"),
                res.getString("Nama"),
                res.getString("jabatan"),
                res.getString("Lisensi")
            });
        }
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Gagal mencari data: " + e.getMessage());
    }
    }//GEN-LAST:event_btnCariActionPerformed

    private void tableKruMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableKruMouseClicked
        // TODO add your handling code here:
    int barisTerpilih = tableKru.getSelectedRow();
    
    if (barisTerpilih >= 0) {
        txtID.setText(tableKru.getValueAt(barisTerpilih, 0).toString());
        txtNama.setText(tableKru.getValueAt(barisTerpilih, 1).toString());
        cbJabatan.setSelectedItem(tableKru.getValueAt(barisTerpilih, 2).toString());
        txtLisensi.setText(tableKru.getValueAt(barisTerpilih, 3).toString());
    }
    }//GEN-LAST:event_tableKruMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        
       try {
    // 1. Ambil data peran dari sesi
    String peran = login.usersession.getRole();
    
    // 2. Tentukan tujuan berdasarkan peran
    if ("Administrator".equalsIgnoreCase(peran)) {
        new dashboard.dashboard_admin().setVisible(true);
    } else {
        new dashboard.dashboard_kasir().setVisible(true);
    }
    
    // 3. Baru tutup form yang sekarang
    this.dispose();
    
} catch (Exception e) {
    // Jika sesi hilang, arahkan ke login
    new login.login().setVisible(true);
    this.dispose();
}
    
    }//GEN-LAST:event_jButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(kru.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(kru.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(kru.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(kru.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> {
         new kru().setVisible(true);
});
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cbJabatan;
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
    private javax.swing.JTable tableKru;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtLisensi;
    private javax.swing.JTextField txtNama;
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


