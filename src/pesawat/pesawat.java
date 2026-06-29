/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pesawat;

import javax.swing.text.AbstractDocument;
import javax.swing.text.DocumentFilter;
import javax.swing.text.BadLocationException;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import koneksi.koneksi;

/**
 *
 * @author nofal
 */
public class pesawat extends javax.swing.JFrame {
    
    public pesawat() {
        
    setTitle("Manajemen Armada SORA - Pesawat");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(1100, 650);
    setLocationRelativeTo(null);
    getContentPane().setBackground(new Color(245, 240, 230));
    
    initComponents();
    applyModernStyle();
    loadData();
    }
    
private void applyModernStyle() {
        // Mengubah desain kotak teks dan tombol menjadi melengkung
        txtCari.putClientProperty("JComponent.roundRect", true);
        txtIDPesawat.putClientProperty("JComponent.roundRect", true);
        txtKodeEkor.putClientProperty("JComponent.roundRect", true);
        txtTipePesawat.putClientProperty("JComponent.roundRect", true);
        txtKapasitasEkonomi.putClientProperty("JComponent.roundRect", true);
        txtKapasitasBisnis.putClientProperty("JComponent.roundRect", true);

        btnCari.putClientProperty("JButton.buttonType", "roundRect");
        btnUbah.putClientProperty("JButton.buttonType", "roundRect");
        btnHapus.putClientProperty("JButton.buttonType", "roundRect");
        btnSimpan.putClientProperty("JButton.buttonType", "roundRect");
        btnBatal.putClientProperty("JButton.buttonType", "roundRect");

        // Memberikan warna khusus pada setiap tombol untuk membedakan fungsinya
        btnSimpan.setBackground(new Color(33, 115, 211));
        btnSimpan.setForeground(Color.WHITE);
        
        btnUbah.setBackground(new Color(230, 162, 44));
        btnUbah.setForeground(Color.WHITE);
        
        btnHapus.setBackground(new Color(219, 68, 85));
        btnHapus.setForeground(Color.WHITE);
        
        btnBatal.setBackground(new Color(108, 117, 125)); 
        btnBatal.setForeground(Color.WHITE);

        Dimension size = new Dimension(100, 30);
        btnUbah.setPreferredSize(size);
        btnHapus.setPreferredSize(size);
        btnBatal.setPreferredSize(size); 

        Dimension size2 = new Dimension(90, 30);
        btnSimpan.setPreferredSize(size2);

        jPanel1.setOpaque(false);
        jPanel1.putClientProperty("FlatLaf.style", "arc: 30; background: #FFFFFF");

        jPanel2.setOpaque(false);
        jPanel2.putClientProperty("FlatLaf.style", "arc: 30; background: #FFFFFF");

        jScrollPane1.setOpaque(false);
        jScrollPane1.setBackground(Color.WHITE);
        jScrollPane1.getViewport().setOpaque(false);
        jScrollPane1.getViewport().setBackground(Color.WHITE);
        jScrollPane1.setBorder(new com.formdev.flatlaf.ui.FlatLineBorder(
            new java.awt.Insets(1, 1, 1, 1), new java.awt.Color(210, 210, 210), 1, 15
        ));

        tablePesawat.setBackground(Color.WHITE);
        tablePesawat.setOpaque(true);
        tablePesawat.setRowHeight(35);
        tablePesawat.setShowHorizontalLines(false);
        tablePesawat.setShowVerticalLines(false);

        DefaultTableModel model = (DefaultTableModel) tablePesawat.getModel();
        model.setRowCount(0);

        RoundedCellRenderer rendererBulat = new RoundedCellRenderer();
        for (int i = 0; i < tablePesawat.getColumnCount(); i++) {
            tablePesawat.getColumnModel().getColumn(i).setCellRenderer(rendererBulat);
        }

        javax.swing.table.JTableHeader header = tablePesawat.getTableHeader();
        header.setBackground(new Color(245, 235, 215));
        header.setFont(new Font("SansSerif", Font.BOLD, 12));
        header.setPreferredSize(new java.awt.Dimension(0, 50));
        
        txtKodeEkor.setText("PK-");
        
        // Mengunci teks awalan PK- agar pengguna tidak menghapusnya
        ((AbstractDocument) txtKodeEkor.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void remove(FilterBypass fb, int offset, int length) throws BadLocationException {
                if (offset < 3) return; 
                super.remove(fb, offset, length);
            }
        });

        generateIDPesawat(); 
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
    
    private void generateIDPesawat() {
        // Mencari ID pesawat paling besar di database untuk membuat nomor urut baru
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            String sql = "SELECT MAX(id_pesawat) AS max_id FROM pesawat";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            if (res.next()) {
                int idTerbesar = res.getInt("max_id");
                txtIDPesawat.setText(String.valueOf(idTerbesar + 1));
            } else {
                txtIDPesawat.setText("1"); 
            }
        } catch (Exception e) {
        }
    }
    
    private void loadData() {
        // Menarik data dari database dan menampilkannya ke dalam tabel aplikasi
        DefaultTableModel model = (DefaultTableModel) tablePesawat.getModel();
        model.setRowCount(0);
        
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            String sql = "SELECT * FROM pesawat";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getString("id_pesawat"),
                    res.getString("kode_ekor"),
                    res.getString("tipe"),
                    res.getString("kapasitas_ekonomi"),
                    res.getString("kapasitas_bisnis")
                });
            }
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
        tablePesawat = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtIDPesawat = new javax.swing.JTextField();
        txtKodeEkor = new javax.swing.JTextField();
        txtTipePesawat = new javax.swing.JTextField();
        txtKapasitasEkonomi = new javax.swing.JTextField();
        txtKapasitasBisnis = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setText("Data Pesawat");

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

        tablePesawat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID Pesawat", "Kode Ekor", "Tipe Pesawat", "Kapasitas Ekonomi", "Kapasitas Bisnis"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablePesawat.getTableHeader().setReorderingAllowed(false);
        tablePesawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablePesawatMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablePesawat);
        if (tablePesawat.getColumnModel().getColumnCount() > 0) {
            tablePesawat.getColumnModel().getColumn(0).setResizable(false);
            tablePesawat.getColumnModel().getColumn(1).setResizable(false);
            tablePesawat.getColumnModel().getColumn(2).setResizable(false);
            tablePesawat.getColumnModel().getColumn(3).setResizable(false);
            tablePesawat.getColumnModel().getColumn(4).setResizable(false);
        }

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 371, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel1))
                        .addGap(0, 217, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1)
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Form Pesawat");

        jLabel3.setText("ID Pesawat");

        jLabel4.setText("Kode Ekor");

        jLabel5.setText("Tipe Pesawat");

        jLabel6.setText("Kapasitas Ekonomi");

        jLabel7.setText("Kapasitas Bisnis");

        txtIDPesawat.setEditable(false);
        txtIDPesawat.setBackground(new java.awt.Color(204, 204, 204));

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
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(txtKodeEkor)
                    .addComponent(txtTipePesawat)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtKapasitasEkonomi)
                    .addComponent(txtKapasitasBisnis)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(txtIDPesawat))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jPanel2Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btnBatal, btnHapus, btnUbah});

        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addGap(3, 3, 3)
                .addComponent(txtIDPesawat, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtKodeEkor, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addGap(5, 5, 5)
                .addComponent(txtTipePesawat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtKapasitasEkonomi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtKapasitasBisnis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBatal)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        jPanel2Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btnBatal, btnHapus, btnUbah});

        jPanel2Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {txtIDPesawat, txtKapasitasBisnis, txtKapasitasEkonomi, txtKodeEkor, txtTipePesawat});

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setText("Manajemen Armada SORA - Pesawat");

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
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 366, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 31, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(35, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed

    }//GEN-LAST:event_txtCariActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
String kodeEkor = txtKodeEkor.getText().trim().toUpperCase();

    if (kodeEkor.isEmpty() || kodeEkor.equals("PK-") ||
        txtTipePesawat.getText().trim().isEmpty() || 
        txtKapasitasEkonomi.getText().trim().isEmpty() || 
        txtKapasitasBisnis.getText().trim().isEmpty()) {
        
        javax.swing.JOptionPane.showMessageDialog(this, "Mohon lengkapi semua data pesawat terlebih dahulu!", "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
        return; 
    }

    if (!kodeEkor.startsWith("PK-") || kodeEkor.length() != 6) {
        javax.swing.JOptionPane.showMessageDialog(this, "Kode Ekor harus diawali 'PK-' dan diikuti tepat 3 huruf (contoh: PK-SRA)!", "Format Tidak Valid", javax.swing.JOptionPane.WARNING_MESSAGE);
        return; 
    }

    try {
        java.sql.Connection conn = koneksi.koneksiDB();
        
        String sql = "INSERT INTO pesawat (kode_ekor, tipe, kapasitas_ekonomi, kapasitas_bisnis, id_pesawat) VALUES (?, ?, ?, ?, ?)";
        java.sql.PreparedStatement pst = conn.prepareStatement(sql);
        
        pst.setString(1, kodeEkor); // Masukkan variabel yang sudah tervalidasi & uppercase
        pst.setString(2, txtTipePesawat.getText());
        pst.setString(3, txtKapasitasEkonomi.getText());
        pst.setString(4, txtKapasitasBisnis.getText());
        pst.setInt(5, Integer.parseInt(txtIDPesawat.getText()));
        
        pst.execute();
        
        javax.swing.JOptionPane.showMessageDialog(this, "Sukses menyimpan data baru!");
        
        loadData();
        generateIDPesawat();
        clearForm();
        
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + e.getMessage());
    }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed

    generateIDPesawat();
    clearForm();
    }//GEN-LAST:event_btnBatalActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed

// Menghapus data baris pesawat yang dipilih pengguna pada tabel
        int barisTerpilih = tablePesawat.getSelectedRow();
        if (barisTerpilih >= 0) {
            try {
                java.sql.Connection conn = koneksi.koneksiDB();
                String id = tablePesawat.getValueAt(barisTerpilih, 0).toString();
                String sql = "DELETE FROM pesawat WHERE id_pesawat = ?";
                java.sql.PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, id);
                pst.execute();
                
                javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil dihapus");
                loadData();
                generateIDPesawat();
                clearForm();
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Gagal menghapus: " + e.getMessage());
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Pilih baris data terlebih dahulu.");
        }
    
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed

String kodeEkor = txtKodeEkor.getText().trim().toUpperCase();

        if (kodeEkor.isEmpty() || kodeEkor.equals("PK-") ||
            txtTipePesawat.getText().trim().isEmpty() || 
            txtKapasitasEkonomi.getText().trim().isEmpty() || 
            txtKapasitasBisnis.getText().trim().isEmpty()) {
            
            javax.swing.JOptionPane.showMessageDialog(this, "Mohon lengkapi semua data sebelum diubah!", "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
            return; 
        }

        if (!kodeEkor.startsWith("PK-") || kodeEkor.length() != 6) {
            javax.swing.JOptionPane.showMessageDialog(this, "Kode Ekor harus diawali 'PK-' dan diikuti tepat 3 huruf (contoh: PK-SRA)!", "Format Tidak Valid", javax.swing.JOptionPane.WARNING_MESSAGE);
            return; 
        }

        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            
            // Menyimpan perubahan data pada pesawat yang sudah ada
            String sql = "UPDATE pesawat SET kode_ekor = ?, tipe = ?, kapasitas_ekonomi = ?, kapasitas_bisnis = ? WHERE id_pesawat = ?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, kodeEkor); 
            pst.setString(2, txtTipePesawat.getText());
            pst.setString(3, txtKapasitasEkonomi.getText());
            pst.setString(4, txtKapasitasBisnis.getText());
            pst.setInt(5, Integer.parseInt(txtIDPesawat.getText()));
            
            pst.execute();
            
            javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil diubah!");
            
            loadData();
            generateIDPesawat();
            clearForm();
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed

    // Memfilter data tabel pesawat berdasarkan teks pencarian pengguna    
    String kataKunci = "%" + txtCari.getText() + "%";
    DefaultTableModel model = (DefaultTableModel) tablePesawat.getModel();
    model.setRowCount(0);

    try {
        java.sql.Connection conn = koneksi.koneksiDB();
        
        String sql = "SELECT * FROM pesawat WHERE id_pesawat LIKE ? OR kode_ekor LIKE ? OR tipe LIKE ?";
        java.sql.PreparedStatement pst = conn.prepareStatement(sql);
        
        pst.setString(1, kataKunci);
        pst.setString(2, kataKunci);
        pst.setString(3, kataKunci);
        
        java.sql.ResultSet res = pst.executeQuery();
        
        while (res.next()) {
            model.addRow(new Object[]{
                res.getString("id_pesawat"),
                res.getString("kode_ekor"),
                res.getString("tipe"),
                res.getString("kapasitas_ekonomi"),
                res.getString("kapasitas_bisnis")
            });
        }
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Gagal mencari data: " + e.getMessage());
    }

    }//GEN-LAST:event_btnCariActionPerformed

    private void tablePesawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablePesawatMouseClicked

        int barisTerpilih = tablePesawat.getSelectedRow();
    
    if (barisTerpilih >= 0) {
        txtIDPesawat.setText(tablePesawat.getValueAt(barisTerpilih, 0).toString());
        txtKodeEkor.setText(tablePesawat.getValueAt(barisTerpilih, 1).toString());
        txtTipePesawat.setText(tablePesawat.getValueAt(barisTerpilih, 2).toString());
        txtKapasitasEkonomi.setText(tablePesawat.getValueAt(barisTerpilih, 3).toString());
        txtKapasitasBisnis.setText(tablePesawat.getValueAt(barisTerpilih, 4).toString());
    }
    }//GEN-LAST:event_tablePesawatMouseClicked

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
    
    private void clearForm() {
    txtKodeEkor.setText("PK-"); // Otomatis terisi PK-
    txtTipePesawat.setText("");
    txtKapasitasEkonomi.setText("");
    txtKapasitasBisnis.setText("");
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
            java.util.logging.Logger.getLogger(pesawat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(pesawat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(pesawat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(pesawat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        
        FlatLightLaf.setup();
    java.awt.EventQueue.invokeLater(() -> {
         new pesawat().setVisible(true);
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
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablePesawat;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtIDPesawat;
    private javax.swing.JTextField txtKapasitasBisnis;
    private javax.swing.JTextField txtKapasitasEkonomi;
    private javax.swing.JTextField txtKodeEkor;
    private javax.swing.JTextField txtTipePesawat;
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


