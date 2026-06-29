/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package tiketdetailpesawat;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import koneksi.koneksi;

/**
 *
 * @author nofal
 */
  

public class tiketdetail extends javax.swing.JFrame {

        /**
         * Creates new form tiket
         */
public tiketdetail() {

        setTitle("Manajemen Armada SORA - Tiket Detail");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 240, 230));
        
        initComponents();
        applyModernStyle();
        loadData();
        sesuaikanLebarKolom(tableTiketDetail);
        loadDataReservasi(); 
        loadDataJadwal();
        }

private void applyModernStyle() {
        txtCari.putClientProperty("JComponent.roundRect", true);
        txtIDTiket.putClientProperty("JComponent.roundRect", true);
        cbIDReservasi.putClientProperty("JComponent.roundRect", true);
        cbIDJadwal.putClientProperty("JComponent.roundRect", true);
        txtNamaPenumpang.putClientProperty("JComponent.roundRect", true);
        txtNomorIdentitas.putClientProperty("JComponent.roundRect", true);
        cbKelas.putClientProperty("JComponent.roundRect", true);
        txtNomorKursi.putClientProperty("JComponent.roundRect", true);
        txtBeratBagasi.putClientProperty("JComponent.roundRect", true);

        btnCari.putClientProperty("JButton.buttonType", "roundRect");
        btnUbah.putClientProperty("JButton.buttonType", "roundRect");
        btnHapus.putClientProperty("JButton.buttonType", "roundRect");
        btnBatal.putClientProperty("JButton.buttonType", "roundRect");
        btnSimpan.putClientProperty("JButton.buttonType", "roundRect");

        btnSimpan.setBackground(new Color(33, 115, 211));
        btnSimpan.setForeground(Color.WHITE);
        btnBatal.setBackground(new Color(108, 117, 125)); 
        btnBatal.setForeground(Color.WHITE);           
        
        tableTiketDetail.setBackground(Color.WHITE);
        tableTiketDetail.setOpaque(true);
        jScrollPane1.getViewport().setBackground(Color.WHITE);
        jScrollPane1.setBackground(Color.WHITE);

        tableTiketDetail.setRowHeight(35);
        tableTiketDetail.setShowHorizontalLines(false);
        tableTiketDetail.setShowVerticalLines(false);

        DefaultTableModel model = (DefaultTableModel) tableTiketDetail.getModel();
        model.setRowCount(0);

        RoundedCellRenderer rendererBulat = new RoundedCellRenderer();
        for (int i = 0; i < tableTiketDetail.getColumnCount(); i++) {
            tableTiketDetail.getColumnModel().getColumn(i).setCellRenderer(rendererBulat);
        }

        javax.swing.table.JTableHeader header = tableTiketDetail.getTableHeader();
        header.setBackground(new Color(245, 235, 215));
        header.setFont(new Font("SansSerif", Font.BOLD, 12));
        tableTiketDetail.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 50));
        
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
        
        txtBiayaBagasi.setEditable(false);
txtBiayaBagasi.setBackground(new Color(230, 230, 230)); // Warna abu-abu agar terlihat terkunci

        generateIDTiket();
        }

     
private void generateIDTiket() {
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            String sql = "SELECT MAX(id_tiket) AS max_id FROM tiket_detail";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            if (res.next()) {
                int idTerbesar = res.getInt("max_id");
                txtIDTiket.setText(String.valueOf(idTerbesar + 1));
            } else {
                txtIDTiket.setText("1"); // Jika tabel masih kosong sama sekali
            }
        } catch (Exception e) {
            System.out.println("Error Generate ID: " + e.getMessage());
        }
    }

private void sesuaikanLebarKolom(javax.swing.JTable table) {
        table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF); 
        javax.swing.table.TableColumnModel columnModel = table.getColumnModel();

        for (int column = 0; column < table.getColumnCount(); column++) {
            int lebarMaksimal = 80; 

            javax.swing.table.TableCellRenderer headerRenderer = table.getTableHeader().getDefaultRenderer();
            java.awt.Component headerComp = headerRenderer.getTableCellRendererComponent(
                    table, columnModel.getColumn(column).getHeaderValue(), false, false, 0, column);
            lebarMaksimal = Math.max(lebarMaksimal, headerComp.getPreferredSize().width + 45); 

            for (int row = 0; row < table.getRowCount(); row++) {
                javax.swing.table.TableCellRenderer cellRenderer = table.getCellRenderer(row, column);
                java.awt.Component cellComp = table.prepareRenderer(cellRenderer, row, column);
                lebarMaksimal = Math.max(cellComp.getPreferredSize().width + 45, lebarMaksimal);
            }

            columnModel.getColumn(column).setPreferredWidth(lebarMaksimal);
            columnModel.getColumn(column).setMinWidth(lebarMaksimal);
        }
    }

private void loadDataReservasi() {
        cbIDReservasi.removeAllItems();
        cbIDReservasi.addItem("-- Pilih Reservasi --");
        
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            String sql = "SELECT id_reservasi, kode_booking, email_pemesan FROM reservasi";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            while (res.next()) {
                String id = res.getString("id_reservasi");
                String kode = res.getString("kode_booking");
                String email = res.getString("email_pemesan");
                
                // Format: "1 - BKG001 - budi@email.com"
                cbIDReservasi.addItem(id + " - " + kode + " - " + email);
            }
        } catch (Exception e) {
            System.out.println("Gagal memuat data Reservasi: " + e.getMessage());
        }
    }

    private void loadDataJadwal() {
        cbIDJadwal.removeAllItems();
        cbIDJadwal.addItem("-- Pilih Jadwal --");
        
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            String sql = "SELECT id_jadwal, kode_penerbangan, waktu_berangkat FROM jadwal_penerbangan";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            while (res.next()) {
                String id = res.getString("id_jadwal");
                String kode = res.getString("kode_penerbangan");
                String waktu = res.getString("waktu_berangkat");
                
                // Format: "1 - SRA101 (2026-06-18 15:41:00)"
                cbIDJadwal.addItem(id + " - " + kode + " (" + waktu + ")");
            }
        } catch (Exception e) {
            System.out.println("Gagal memuat data Jadwal: " + e.getMessage());
        }
    }
    
private void loadData() {
        DefaultTableModel model = (DefaultTableModel) tableTiketDetail.getModel();
        model.setRowCount(0);
        
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            
            // Tambahkan j.waktu_berangkat di query SELECT
            String sql = "SELECT t.id_tiket, r.kode_booking, j.kode_penerbangan, j.waktu_berangkat, t.nama_penumpang, t.nomor_identitas, t.kelas, t.nomor_kursi, t.berat_bagasi, t.biaya_bagasi " +
                         "FROM tiket_detail t " +
                         "JOIN reservasi r ON t.id_reservasi = r.id_reservasi " +
                         "JOIN jadwal_penerbangan j ON t.id_jadwal = j.id_jadwal";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            while (res.next()) {
                // Gabungkan Kode Penerbangan dan Waktu
                String infoPenerbangan = res.getString("kode_penerbangan") + " (" + res.getString("waktu_berangkat") + ")";
                
                model.addRow(new Object[]{
                    res.getString("id_tiket"),
                    res.getString("kode_booking"), 
                    infoPenerbangan, // Menampilkan: 1A0T (2026-06-18 15:41:00)
                    res.getString("nama_penumpang"),
                    res.getString("nomor_identitas"),
                    res.getString("kelas"),
                    res.getString("nomor_kursi"),
                    res.getString("berat_bagasi"),
                    res.getString("biaya_bagasi")
                });
            }
            
            sesuaikanLebarKolom(tableTiketDetail); 
            generateIDTiket();
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mengambil data: " + e.getMessage());
        }
    }

        /**
         * This method is called from within the constructor to initialize the
         * form. WARNING: Do NOT modify this code. The content of this method is
         * always regenerated by the Form Editor.
         */
        @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField1 = new javax.swing.JTextField();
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
        tableTiketDetail = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        lblIdTiket = new javax.swing.JLabel();
        lblIdJadwal = new javax.swing.JLabel();
        lblNamaPenumpang = new javax.swing.JLabel();
        lblNomorIdentitas = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtIDTiket = new javax.swing.JTextField();
        lblKodeBooking = new javax.swing.JLabel();
        cbIDReservasi = new javax.swing.JComboBox<>();
        cbIDJadwal = new javax.swing.JComboBox<>();
        lblKelas = new javax.swing.JLabel();
        lblNomorKursi = new javax.swing.JLabel();
        lblBeratBagasi = new javax.swing.JLabel();
        cbKelas = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        txtBeratBagasi = new javax.swing.JTextField();
        txtNomorIdentitas = new javax.swing.JTextField();
        txtNamaPenumpang = new javax.swing.JTextField();
        txtNomorKursi = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        lblBeratBagasi1 = new javax.swing.JLabel();
        txtBiayaBagasi = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        jTextField1.setText("jTextField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setText("Data Tiket Detail");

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

        tableTiketDetail.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID Tiket", "Kode Booking", "Penerbangan", "Penumpang", "No Identitas", "Kelas", "No Kursi", "Berat Bagasi", "Biaya bagasi"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tableTiketDetail.getTableHeader().setReorderingAllowed(false);
        tableTiketDetail.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableTiketDetailMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableTiketDetail);
        if (tableTiketDetail.getColumnModel().getColumnCount() > 0) {
            tableTiketDetail.getColumnModel().getColumn(0).setResizable(false);
            tableTiketDetail.getColumnModel().getColumn(1).setResizable(false);
            tableTiketDetail.getColumnModel().getColumn(2).setResizable(false);
            tableTiketDetail.getColumnModel().getColumn(3).setResizable(false);
            tableTiketDetail.getColumnModel().getColumn(4).setResizable(false);
            tableTiketDetail.getColumnModel().getColumn(5).setResizable(false);
            tableTiketDetail.getColumnModel().getColumn(6).setResizable(false);
            tableTiketDetail.getColumnModel().getColumn(7).setResizable(false);
        }

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCari)
                                .addGap(0, 223, Short.MAX_VALUE))
                            .addComponent(jScrollPane1))
                        .addContainerGap())))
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
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 457, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setToolTipText("ID Tiket");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Form Tiket Detail");

        lblIdTiket.setText("ID Tiket");

        lblIdJadwal.setText("Penerbangan");

        lblNamaPenumpang.setText("Nama Penumpang");

        lblNomorIdentitas.setText("Nomor Identitas");

        txtIDTiket.setEditable(false);
        txtIDTiket.setBackground(new java.awt.Color(204, 204, 204));
        txtIDTiket.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIDTiketActionPerformed(evt);
            }
        });

        lblKodeBooking.setText("Kode Booking");

        cbIDReservasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbIDReservasiActionPerformed(evt);
            }
        });

        cbIDJadwal.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));
        cbIDJadwal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbIDJadwalActionPerformed(evt);
            }
        });

        lblKelas.setText("Kelas ");

        lblNomorKursi.setText("Nomor Kursi");

        lblBeratBagasi.setText("Berat Bagasi (kg)");

        cbKelas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ekonomi", "Bisnis" }));

        txtBeratBagasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBeratBagasiKeyReleased(evt);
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

        lblBeratBagasi1.setText("Biaya Bagasi");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtBiayaBagasi, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNomorIdentitas, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbIDReservasi, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtBeratBagasi, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNamaPenumpang)
                            .addComponent(cbIDJadwal, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtIDTiket, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                            .addGap(77, 77, 77)
                                            .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addComponent(cbKelas, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(lblBeratBagasi)
                                    .addComponent(lblKelas, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblIdJadwal)
                                    .addComponent(lblNamaPenumpang)
                                    .addComponent(lblNomorIdentitas)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel2)
                                    .addComponent(lblIdTiket))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblNomorKursi)
                                    .addComponent(txtNomorKursi, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addContainerGap())
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(btnSimpan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addComponent(lblKodeBooking, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblBeratBagasi1))
                        .addGap(0, 16, Short.MAX_VALUE))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblIdTiket)
                .addGap(3, 3, 3)
                .addComponent(txtIDTiket, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblKodeBooking)
                .addGap(3, 3, 3)
                .addComponent(cbIDReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblIdJadwal)
                .addGap(9, 9, 9)
                .addComponent(cbIDJadwal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblNamaPenumpang)
                .addGap(5, 5, 5)
                .addComponent(txtNamaPenumpang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblNomorIdentitas)
                .addGap(3, 3, 3)
                .addComponent(txtNomorIdentitas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblKelas)
                        .addComponent(lblNomorKursi))
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbKelas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNomorKursi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblBeratBagasi)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtBeratBagasi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblBeratBagasi1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtBiayaBagasi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus)
                    .addComponent(btnBatal))
                .addGap(18, 18, 18)
                .addComponent(btnSimpan)
                .addGap(18, 18, 18)
                .addComponent(jLabel12)
                .addGap(115, 115, 115))
        );

        jPanel2Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btnBatal, btnHapus, btnSimpan, btnUbah});

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Manajemen Armada SORA-Kru Penerbangan");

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
                .addGap(24, 24, 24)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)))
                .addContainerGap(29, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 559, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(126, 126, 126))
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
            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 620, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCariActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
String kataKunci = "%" + txtCari.getText().trim() + "%";
        DefaultTableModel model = (DefaultTableModel) tableTiketDetail.getModel();
        model.setRowCount(0);

        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            
            // Tambahkan j.waktu_berangkat di query SELECT
            String sql = "SELECT t.id_tiket, r.kode_booking, j.kode_penerbangan, j.waktu_berangkat, t.nama_penumpang, t.nomor_identitas, t.kelas, t.nomor_kursi, t.berat_bagasi, t.biaya_bagasi " +
                         "FROM tiket_detail t " +
                         "JOIN reservasi r ON t.id_reservasi = r.id_reservasi " +
                         "JOIN jadwal_penerbangan j ON t.id_jadwal = j.id_jadwal " +
                         "WHERE t.id_tiket LIKE ? OR r.kode_booking LIKE ? OR j.kode_penerbangan LIKE ? OR t.nama_penumpang LIKE ?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, kataKunci);
            pst.setString(2, kataKunci);
            pst.setString(3, kataKunci);
            pst.setString(4, kataKunci);
            
            java.sql.ResultSet res = pst.executeQuery();
            while (res.next()) {
                // Gabungkan Kode Penerbangan dan Waktu
                String infoPenerbangan = res.getString("kode_penerbangan") + " (" + res.getString("waktu_berangkat") + ")";
                
                model.addRow(new Object[]{
                    res.getString("id_tiket"),
                    res.getString("kode_booking"),
                    infoPenerbangan, // Menampilkan: 1A0T (2026-06-18 15:41:00)
                    res.getString("nama_penumpang"),
                    res.getString("nomor_identitas"),
                    res.getString("kelas"),
                    res.getString("nomor_kursi"),
                    res.getString("berat_bagasi"),
                    res.getString("biaya_bagasi")
                });
            }
            sesuaikanLebarKolom(tableTiketDetail); 
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mencari data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void cmbIdJadwalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbIdJadwalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbIdJadwalActionPerformed

    private void cmbKodeBookingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbKodeBookingActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbKodeBookingActionPerformed

    private void txtNamaPenumpangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaPenumpangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaPenumpangActionPerformed
    // TODO add your handling code here:
    // TODO add your handling code here:
    // TODO add your handling code here:
    // TODO add your handling code here:
    // TODO add your handling code here:

    private void txtNomorIdentitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomorIdentitasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomorIdentitasActionPerformed
    // TODO add your handling code here
    // TODO add your handling code here:
    // TODO add your handling code here:
    // TODO add your handling code here:
    // TODO add your handling code here:
    // TODO add your handling code here:

    private void cmbKelasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox3ActionPerformed

    private void txtBeratBagasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here;
          try {

        int berat =
                Integer.parseInt(txtBeratBagasi.getText());

        int biaya = 0;

        if (berat > 20) {
            biaya = ((berat - 20) / 5 + 1) * 50000;
        }


    } catch (NumberFormatException e) {


    }
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void tableTiketDetailMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableTiketDetailMouseClicked
int barisTerpilih = tableTiketDetail.getSelectedRow();
        if (barisTerpilih >= 0) {
            txtIDTiket.setText(tableTiketDetail.getValueAt(barisTerpilih, 0).toString());
            
            // Cocokkan ComboBox Reservasi
            String kodeBookingTabel = tableTiketDetail.getValueAt(barisTerpilih, 1).toString();
            for (int i = 0; i < cbIDReservasi.getItemCount(); i++) {
                if (cbIDReservasi.getItemAt(i).contains(" - " + kodeBookingTabel + " -")) {
                    cbIDReservasi.setSelectedIndex(i);
                    break; 
                }
            }
            
            // Cocokkan ComboBox Jadwal (sekarang mencari kecocokan utuh beserta waktunya)
            String infoTerbangTabel = tableTiketDetail.getValueAt(barisTerpilih, 2).toString();
            for (int i = 0; i < cbIDJadwal.getItemCount(); i++) {
                if (cbIDJadwal.getItemAt(i).contains(" - " + infoTerbangTabel)) {
                    cbIDJadwal.setSelectedIndex(i);
                    break;
                }
            }
            
            txtNamaPenumpang.setText(tableTiketDetail.getValueAt(barisTerpilih, 3).toString());
            txtNomorIdentitas.setText(tableTiketDetail.getValueAt(barisTerpilih, 4).toString());
            cbKelas.setSelectedItem(tableTiketDetail.getValueAt(barisTerpilih, 5).toString());
            txtNomorKursi.setText(tableTiketDetail.getValueAt(barisTerpilih, 6).toString());
            txtBeratBagasi.setText(tableTiketDetail.getValueAt(barisTerpilih, 7).toString());
            
            if (tableTiketDetail.getColumnCount() > 8) {
                txtBiayaBagasi.setText(tableTiketDetail.getValueAt(barisTerpilih, 8).toString());
            }
        }
    }//GEN-LAST:event_tableTiketDetailMouseClicked

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
        int barisTerpilih = tableTiketDetail.getSelectedRow();
        if (barisTerpilih >= 0) {
            try {
                java.sql.Connection conn = koneksi.koneksiDB();
                String id = tableTiketDetail.getValueAt(barisTerpilih, 0).toString();
                String sql = "DELETE FROM tiket_detail WHERE id_tiket = ?";
                java.sql.PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, id);
                pst.execute();

                javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil dihapus");
                loadData();
                generateIDTiket();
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
        if (txtIDTiket.getText().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Pilih data dari tabel untuk diubah!");
            return;
        }

        java.sql.Connection conn = koneksi.koneksiDB();
        // SQL Update harus memiliki 9 parameter
        String sql = "UPDATE tiket_detail SET id_reservasi = ?, id_jadwal = ?, nama_penumpang = ?, nomor_identitas = ?, kelas = ?, nomor_kursi = ?, berat_bagasi = ?, biaya_bagasi = ? WHERE id_tiket = ?";
        java.sql.PreparedStatement pst = conn.prepareStatement(sql);
        
        pst.setString(1, cbIDReservasi.getSelectedItem().toString().split(" - ")[0]);
        pst.setString(2, cbIDJadwal.getSelectedItem().toString().split(" - ")[0]);
        pst.setString(3, txtNamaPenumpang.getText());
        pst.setString(4, txtNomorIdentitas.getText());
        pst.setString(5, cbKelas.getSelectedItem().toString());
        pst.setString(6, txtNomorKursi.getText());
        pst.setString(7, txtBeratBagasi.getText());
        pst.setString(8, txtBiayaBagasi.getText());
        pst.setInt(9, Integer.parseInt(txtIDTiket.getText()));
        
        pst.execute();
        javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil diubah!");
        
        loadData();
        generateIDTiket();
        clearForm();
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage());
    }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        // TODO add your handling code here;
        generateIDTiket();
        clearForm();
    }//GEN-LAST:event_btnBatalActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
try {
        if (cbIDReservasi.getSelectedIndex() <= 0 || cbIDJadwal.getSelectedIndex() <= 0 || 
            txtNamaPenumpang.getText().isEmpty() || txtNomorIdentitas.getText().isEmpty() || 
            txtNomorKursi.getText().isEmpty() || txtBeratBagasi.getText().isEmpty()) {
            
            javax.swing.JOptionPane.showMessageDialog(this, "Mohon lengkapi semua data tiket!");
            return;
        }

        java.sql.Connection conn = koneksi.koneksiDB();
        // SQL harus memiliki 9 tanda tanya (?)
        String sql = "INSERT INTO tiket_detail (id_reservasi, id_jadwal, nama_penumpang, nomor_identitas, kelas, nomor_kursi, berat_bagasi, biaya_bagasi, id_tiket) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        java.sql.PreparedStatement pst = conn.prepareStatement(sql);
        
        pst.setString(1, cbIDReservasi.getSelectedItem().toString().split(" - ")[0]);
        pst.setString(2, cbIDJadwal.getSelectedItem().toString().split(" - ")[0]);
        pst.setString(3, txtNamaPenumpang.getText());
        pst.setString(4, txtNomorIdentitas.getText());
        pst.setString(5, cbKelas.getSelectedItem().toString());
        pst.setString(6, txtNomorKursi.getText());
        pst.setString(7, txtBeratBagasi.getText());
        pst.setString(8, txtBiayaBagasi.getText());
        pst.setInt(9, Integer.parseInt(txtIDTiket.getText()));
        
        pst.execute();
        javax.swing.JOptionPane.showMessageDialog(this, "Sukses menyimpan data tiket!");
        
        loadData();
        generateIDTiket();
        clearForm();
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + e.getMessage());
    }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void cbIDJadwalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbIDJadwalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbIDJadwalActionPerformed

    private void cbIDReservasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbIDReservasiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbIDReservasiActionPerformed

    private void txtIDTiketActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIDTiketActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIDTiketActionPerformed

    private void txtBeratBagasiKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBeratBagasiKeyReleased
        // TODO add your handling code here:
        try {
        // Tentukan tarif per kg di sini
        int tarifPerKg = 15000; 
        
        // Ambil berat, hitung biaya
        int berat = Integer.parseInt(txtBeratBagasi.getText());
        int totalBiaya = berat * tarifPerKg;
        
        // Tampilkan ke txtBiayaBagasi
        txtBiayaBagasi.setText(String.valueOf(totalBiaya));
    } catch (NumberFormatException e) {
        // Jika kotak dikosongkan, biaya jadi 0
        txtBiayaBagasi.setText("0");
    }
    }//GEN-LAST:event_txtBeratBagasiKeyReleased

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
        cbIDReservasi.setSelectedIndex(0);
        cbIDJadwal.setSelectedIndex(0);
        txtNamaPenumpang.setText("");
        txtNomorIdentitas.setText("");
        cbKelas.setSelectedIndex(0);
        txtNomorKursi.setText("");
        txtBeratBagasi.setText("");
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
    java.util.logging.Logger.getLogger(tiketdetail.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
} catch (InstantiationException ex) {
    java.util.logging.Logger.getLogger(tiketdetail.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
} catch (IllegalAccessException ex) {
    java.util.logging.Logger.getLogger(tiketdetail.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
} catch (javax.swing.UnsupportedLookAndFeelException ex) {
    java.util.logging.Logger.getLogger(tiketdetail.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
}
        //</editor-fold>
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> {
             new tiketdetail().setVisible(true);
        });
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cbIDJadwal;
    private javax.swing.JComboBox<String> cbIDReservasi;
    private javax.swing.JComboBox<String> cbKelas;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lblBeratBagasi;
    private javax.swing.JLabel lblBeratBagasi1;
    private javax.swing.JLabel lblIdJadwal;
    private javax.swing.JLabel lblIdTiket;
    private javax.swing.JLabel lblKelas;
    private javax.swing.JLabel lblKodeBooking;
    private javax.swing.JLabel lblNamaPenumpang;
    private javax.swing.JLabel lblNomorIdentitas;
    private javax.swing.JLabel lblNomorKursi;
    private javax.swing.JTable tableTiketDetail;
    private javax.swing.JTextField txtBeratBagasi;
    private javax.swing.JTextField txtBiayaBagasi;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtIDTiket;
    private javax.swing.JTextField txtNamaPenumpang;
    private javax.swing.JTextField txtNomorIdentitas;
    private javax.swing.JTextField txtNomorKursi;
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

