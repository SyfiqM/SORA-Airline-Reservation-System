/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package reservasi;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Timestamp;
import koneksi.koneksi;

/**
 *
 * @author reza
 */
public class Reservasi extends javax.swing.JFrame {
    
    /**
     * Creates new form pesawat
     */
    public Reservasi() {
        
        setTitle("Manajemen Armada SORA - Reservasi");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 650);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 240, 230));
        
        initComponents();
        applyModernStyle();
        loadData();
    }
    
    private void applyModernStyle() {
        txtCari.putClientProperty("JComponent.roundRect", true);
        txtIDReservasi.putClientProperty("JComponent.roundRect", true);
        txtKodeBooking.putClientProperty("JComponent.roundRect", true);
        txtEmailPemesan.putClientProperty("JComponent.roundRect", true);
        txtTotalHarga.putClientProperty("JComponent.roundRect", true);
        cbStatusPembayaran.putClientProperty("JComponent.roundRect", true);

        txtWaktuPesan.setDateFormatString("yyyy-MM-dd HH:mm:ss");
        Component[] components = txtWaktuPesan.getComponents();
        txtWaktuPesan.removeAll();
        txtWaktuPesan.add(components[0]); 
        txtWaktuPesan.add(components[1]); 
        txtWaktuPesan.revalidate();
        txtWaktuPesan.repaint();

        btnCari.putClientProperty("JButton.buttonType", "roundRect");
        btnUbah.putClientProperty("JButton.buttonType", "roundRect");
        btnHapus.putClientProperty("JButton.buttonType", "roundRect");
        btnBatal.putClientProperty("JButton.buttonType", "roundRect");
        btnSimpan.putClientProperty("JButton.buttonType", "roundRect");

        btnSimpan.setBackground(new Color(33, 115, 211));
        btnSimpan.setForeground(Color.WHITE);
        btnBatal.setBackground(new Color(108, 117, 125)); 
        btnBatal.setForeground(Color.WHITE);           
        
        tableReservasi.setBackground(Color.WHITE);
        tableReservasi.setOpaque(true);
        jScrollPane1.getViewport().setBackground(Color.WHITE);
        jScrollPane1.setBackground(Color.WHITE);

        tableReservasi.setRowHeight(35);
        tableReservasi.setShowHorizontalLines(false);
        tableReservasi.setShowVerticalLines(false);

        DefaultTableModel model = (DefaultTableModel) tableReservasi.getModel();
        model.setRowCount(0);

        RoundedCellRenderer rendererBulat = new RoundedCellRenderer();
        for (int i = 0; i < tableReservasi.getColumnCount(); i++) {
            tableReservasi.getColumnModel().getColumn(i).setCellRenderer(rendererBulat);
        }

        javax.swing.table.JTableHeader header = tableReservasi.getTableHeader();
        header.setBackground(new Color(245, 235, 215));
        header.setFont(new Font("SansSerif", Font.BOLD, 12));
        tableReservasi.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 50));
        
        jScrollPane1.setBorder(new com.formdev.flatlaf.ui.FlatLineBorder(
            new java.awt.Insets(1, 1, 1, 1), new java.awt.Color(210, 210, 210), 1, 15
        ));
        jScrollPane1.setOpaque(false);
        jScrollPane1.getViewport().setOpaque(false);
        
        jPanel1.setOpaque(false);
        jPanel1.putClientProperty("FlatLaf.style", "arc: 30; background: #FFFFFF");

        jPanel2.setOpaque(false);
        jPanel2.putClientProperty("FlatLaf.style", "arc: 30; background: #FFFFFF");

        btnUbah.setBackground(new Color(230, 162, 44));
        btnUbah.setForeground(Color.WHITE);

        btnHapus.setBackground(new Color(219, 68, 85));
        btnHapus.setForeground(Color.WHITE);

        Dimension size = new Dimension(100, 30);
        btnUbah.setPreferredSize(size);
        btnHapus.setPreferredSize(size);
        btnBatal.setPreferredSize(size); 
        
        // --- TAMBAHKAN KODE INI UNTUK JDATECHOOSER ---
        // 1. Membuat ujung text field pada JDateChooser menjadi bulat
        javax.swing.JTextField txtTanggal = (javax.swing.JTextField) txtWaktuPesan.getDateEditor().getUiComponent();
        txtTanggal.putClientProperty("JComponent.roundRect", true);
        
        // 2. (Opsional) Membuat tombol kalendernya ikut membulat agar serasi
        javax.swing.JButton btnKalender = txtWaktuPesan.getCalendarButton();
        if (btnKalender != null) {
            btnKalender.putClientProperty("JButton.buttonType", "roundRect");
        }

        generateIDReservasi();
    }
    
private void sesuaikanLebarKolom(javax.swing.JTable table) {
        // Matikan auto-resize agar Scrollbar Horizontal PASTI muncul
        table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF); 

        javax.swing.table.TableColumnModel columnModel = table.getColumnModel();

        for (int column = 0; column < table.getColumnCount(); column++) {
            int lebarMaksimal = 80; // Lebar minimal dasar

            javax.swing.table.TableCellRenderer headerRenderer = table.getTableHeader().getDefaultRenderer();
            java.awt.Component headerComp = headerRenderer.getTableCellRendererComponent(
                    table, columnModel.getColumn(column).getHeaderValue(), false, false, 0, column);
            lebarMaksimal = Math.max(lebarMaksimal, headerComp.getPreferredSize().width + 40);

            for (int row = 0; row < table.getRowCount(); row++) {
                javax.swing.table.TableCellRenderer cellRenderer = table.getCellRenderer(row, column);
                java.awt.Component cellComp = table.prepareRenderer(cellRenderer, row, column);
                lebarMaksimal = Math.max(cellComp.getPreferredSize().width + 40, lebarMaksimal);
            }

            // ATURAN KHUSUS: Paksa kolom Email (index 2) dan Waktu (index 3) lebih lebar
            if (column == 2) lebarMaksimal = Math.max(lebarMaksimal, 180); 
            if (column == 3) lebarMaksimal = Math.max(lebarMaksimal, 180); 

            // Terapkan dan Kunci lebarnya
            columnModel.getColumn(column).setPreferredWidth(lebarMaksimal);
            columnModel.getColumn(column).setMinWidth(lebarMaksimal);
        }
    }
private void generateIDReservasi() {
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            String sql = "SELECT MAX(id_reservasi) AS max_id FROM reservasi";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            if (res.next()) {
                int idTerbesar = res.getInt("max_id");
                txtIDReservasi.setText(String.valueOf(idTerbesar + 1));
            } else {
                txtIDReservasi.setText("1"); // Jika tabel masih kosong
            }
        } catch (Exception e) {
            // Abaikan jika error saat inisialisasi awal
        }
    }
    
    private void loadData() {
    DefaultTableModel model = (DefaultTableModel) tableReservasi.getModel();
        model.setRowCount(0);
        
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            String sql = "SELECT * FROM reservasi";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getString("id_reservasi"),
                    res.getString("kode_booking"),
                    res.getString("email_pemesan"),
                    res.getTimestamp("waktu_pesan"),
                    res.getString("total_harga"),
                    res.getString("status_pembayaran")
                });
            }
            
            sesuaikanLebarKolom(tableReservasi);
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
        tableReservasi = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtIDReservasi = new javax.swing.JTextField();
        txtKodeBooking = new javax.swing.JTextField();
        txtEmailPemesan = new javax.swing.JTextField();
        txtTotalHarga = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();
        cbStatusPembayaran = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        txtWaktuPesan = new com.toedter.calendar.JDateChooser();
        jLabel9 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setText("Data Reservasi");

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

        tableReservasi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID Reservasi", "Kode Booking", "Email Pemesan", "Waktu Pesan", "Total Harga", "Status Pembayaran"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Long.class, java.lang.Long.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tableReservasi.getTableHeader().setReorderingAllowed(false);
        tableReservasi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableReservasiMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableReservasi);
        if (tableReservasi.getColumnModel().getColumnCount() > 0) {
            tableReservasi.getColumnModel().getColumn(0).setResizable(false);
            tableReservasi.getColumnModel().getColumn(1).setResizable(false);
            tableReservasi.getColumnModel().getColumn(2).setResizable(false);
            tableReservasi.getColumnModel().getColumn(4).setResizable(false);
        }

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 687, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCari))
                            .addComponent(jLabel1))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Form Reservarsi");

        jLabel3.setText("ID Reservasi");

        jLabel4.setText("Kode Booking");

        jLabel5.setText("Email Pemesan");

        jLabel6.setText("Total Harga");

        jLabel7.setText("Status Pembayaran");

        txtIDReservasi.setEditable(false);
        txtIDReservasi.setBackground(new java.awt.Color(204, 204, 204));

        txtTotalHarga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTotalHargaActionPerformed(evt);
            }
        });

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

        cbStatusPembayaran.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Belum Bayar", "Prose Verifikasi", "Lunas", "Dibatalkan" }));
        cbStatusPembayaran.setSelectedIndex(-1);

        jLabel8.setText("Waktu Pesan");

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

        txtWaktuPesan.setDateFormatString("yyyy-MM-dd HH:mm:ss");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnSimpan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addComponent(btnUbah)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnHapus)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnBatal)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(8, 8, 8))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtWaktuPesan, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbStatusPembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTotalHarga, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtEmailPemesan, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtKodeBooking, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel7)
                                    .addComponent(txtIDReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(2, 2, 2)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addGap(3, 3, 3)
                .addComponent(txtIDReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addGap(3, 3, 3)
                .addComponent(txtKodeBooking, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtEmailPemesan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtWaktuPesan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTotalHarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbStatusPembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus)
                    .addComponent(btnBatal))
                .addGap(18, 18, 18)
                .addComponent(btnSimpan)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btnBatal, btnHapus, btnSimpan, btnUbah});

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setText("Manajemen Armada SORA - Reservasi");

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
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel9)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 11, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCariActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
// Validasi Form Kosong
        if (txtKodeBooking.getText().trim().isEmpty() || 
            txtEmailPemesan.getText().trim().isEmpty() || 
            txtTotalHarga.getText().trim().isEmpty() || 
            txtWaktuPesan.getDate() == null || 
            cbStatusPembayaran.getSelectedIndex() == -1) {
            
            javax.swing.JOptionPane.showMessageDialog(this, "Mohon lengkapi semua data reservasi terlebih dahulu!", "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            
            String sql = "INSERT INTO reservasi (kode_booking, email_pemesan, waktu_pesan, total_harga, status_pembayaran, id_reservasi) VALUES (?, ?, ?, ?, ?, ?)";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, txtKodeBooking.getText());
            pst.setString(2, txtEmailPemesan.getText());
            
            java.util.Date tanggalInput = txtWaktuPesan.getDate();
            pst.setTimestamp(3, new Timestamp(tanggalInput.getTime()));
            
            pst.setString(4, txtTotalHarga.getText());
            pst.setString(5, cbStatusPembayaran.getSelectedItem().toString());
            pst.setInt(6, Integer.parseInt(txtIDReservasi.getText()));
            
            pst.execute();
            
            javax.swing.JOptionPane.showMessageDialog(this, "Sukses menyimpan data reservasi baru!");
            
            loadData();
            generateIDReservasi();
            clearForm();
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        // TODO add your handling code here:
        generateIDReservasi();
        clearForm();
    }//GEN-LAST:event_btnBatalActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
        int barisTerpilih = tableReservasi.getSelectedRow();
        if (barisTerpilih >= 0) {
            try {
                java.sql.Connection conn = koneksi.koneksiDB();
                String id = tableReservasi.getValueAt(barisTerpilih, 0).toString();
                String sql = "DELETE FROM reservasi WHERE id_reservasi = ?";
                java.sql.PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, id);
                pst.execute();
                
                javax.swing.JOptionPane.showMessageDialog(this, "Data reservasi berhasil dihapus");
                loadData();
                generateIDReservasi();
                clearForm();
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Gagal menghapus: " + e.getMessage());
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Pilih baris data terlebih dahulu.");
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
try {
            if (txtIDReservasi.getText().trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Pilih data dari tabel terlebih dahulu untuk diubah!");
                return;
            }

            // Validasi Form Kosong
            if (txtKodeBooking.getText().trim().isEmpty() || 
                txtEmailPemesan.getText().trim().isEmpty() || 
                txtTotalHarga.getText().trim().isEmpty() || 
                txtWaktuPesan.getDate() == null || 
                cbStatusPembayaran.getSelectedIndex() == -1) {
                
                javax.swing.JOptionPane.showMessageDialog(this, "Mohon lengkapi semua data sebelum diubah!", "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
                return;
            }

            java.sql.Connection conn = koneksi.koneksiDB();
            
            String sql = "UPDATE reservasi SET kode_booking = ?, email_pemesan = ?, waktu_pesan = ?, total_harga = ?, status_pembayaran = ? WHERE id_reservasi = ?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, txtKodeBooking.getText());
            pst.setString(2, txtEmailPemesan.getText());
            
            java.util.Date tanggalInput = txtWaktuPesan.getDate();
            pst.setTimestamp(3, new Timestamp(tanggalInput.getTime()));
            
            pst.setString(4, txtTotalHarga.getText());
            pst.setString(5, cbStatusPembayaran.getSelectedItem().toString());
            pst.setInt(6, Integer.parseInt(txtIDReservasi.getText()));
            
            pst.execute();
            
            javax.swing.JOptionPane.showMessageDialog(this, "Data reservasi berhasil diubah!");
            
            loadData();
            generateIDReservasi();
            clearForm();
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        // TODO add your handling code here:
        String kataKunci = "%" + txtCari.getText() + "%";
        DefaultTableModel model = (DefaultTableModel) tableReservasi.getModel();
        model.setRowCount(0);

        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            
            String sql = "SELECT * FROM reservasi WHERE id_reservasi LIKE ? OR kode_booking LIKE ? OR email_pemesan LIKE ? OR status_pembayaran LIKE ?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, kataKunci);
            pst.setString(2, kataKunci);
            pst.setString(3, kataKunci);
            pst.setString(4, kataKunci);
            
            java.sql.ResultSet res = pst.executeQuery();
            
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getString("id_reservasi"),
                    res.getString("kode_booking"),
                    res.getString("email_pemesan"),
                    res.getTimestamp("waktu_pesan"),
                    res.getString("total_harga"),
                    res.getString("status_pembayaran")
                });
            }
            
            sesuaikanLebarKolom(tableReservasi);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mencari data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void txtTotalHargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalHargaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotalHargaActionPerformed

    private void tableReservasiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableReservasiMouseClicked
        // TODO add your handling code here:
        int barisTerpilih = tableReservasi.getSelectedRow();
        
        if (barisTerpilih >= 0) {
            txtIDReservasi.setText(tableReservasi.getValueAt(barisTerpilih, 0).toString());
            txtKodeBooking.setText(tableReservasi.getValueAt(barisTerpilih, 1).toString());
            txtEmailPemesan.setText(tableReservasi.getValueAt(barisTerpilih, 2).toString());
            
            if(tableReservasi.getValueAt(barisTerpilih, 3) != null) {
                txtWaktuPesan.setDate((java.util.Date) tableReservasi.getValueAt(barisTerpilih, 3));
            } else {
                txtWaktuPesan.setDate(null);
            }
            
            txtTotalHarga.setText(tableReservasi.getValueAt(barisTerpilih, 4).toString());
            cbStatusPembayaran.setSelectedItem(tableReservasi.getValueAt(barisTerpilih, 5).toString());
        }
    }//GEN-LAST:event_tableReservasiMouseClicked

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

    private void clearForm() {
        txtKodeBooking.setText("");
        txtEmailPemesan.setText("");
        txtWaktuPesan.setDate(null);
        txtTotalHarga.setText("");
        cbStatusPembayaran.setSelectedIndex(-1); // Gunakan -1 agar reset kembali kosong
    }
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
            java.util.logging.Logger.getLogger(Reservasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Reservasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Reservasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Reservasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> {
             new Reservasi().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cbStatusPembayaran;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableReservasi;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtEmailPemesan;
    private javax.swing.JTextField txtIDReservasi;
    private javax.swing.JTextField txtKodeBooking;
    private javax.swing.JTextField txtTotalHarga;
    private com.toedter.calendar.JDateChooser txtWaktuPesan;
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


