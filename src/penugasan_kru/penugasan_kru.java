/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package penugasan_kru;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import koneksi.koneksi;

/**
 *
 * @author nofal
 */
public class penugasan_kru extends javax.swing.JFrame {
    
    /**
     * Creates new form Penugasan Kru
     */
    public penugasan_kru() {
        
        setTitle("Manajemen Armada SORA - Penugasan Kru");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 650);
        getContentPane().setBackground(new Color(245, 240, 230));
        
        initComponents();
        
        applyModernStyle();
        
        loadData();
        tampilJadwal();
        tampilKru();
        setLocationRelativeTo(null);
    }
    
    private void applyModernStyle() {
    txtCari.putClientProperty("JComponent.roundRect", true);
    txtID.putClientProperty("JComponent.roundRect", true);
    cbKru.putClientProperty("JComponent.roundRect", true);

    btnCari.putClientProperty("JButton.buttonType", "roundRect");
    btnUbah.putClientProperty("JButton.buttonType", "roundRect");
    btnHapus.putClientProperty("JButton.buttonType", "roundRect");
    btnSimpan.putClientProperty("JButton.buttonType", "roundRect");
    btnBatal.putClientProperty("JButton.buttonType", "roundRect");

    btnSimpan.setBackground(new Color(33, 115, 211));
    btnSimpan.setForeground(Color.WHITE);
    btnBatal.setBackground(new Color(108, 117, 125)); 
    btnBatal.setForeground(Color.WHITE);           
    
    tablePenugasan.setBackground(Color.WHITE);
    tablePenugasan.setOpaque(true);
    jScrollPane1.getViewport().setBackground(Color.WHITE);
    jScrollPane1.setBackground(Color.WHITE);

    tablePenugasan.setRowHeight(35);
    tablePenugasan.setShowHorizontalLines(false);
    tablePenugasan.setShowVerticalLines(false);

    DefaultTableModel model = (DefaultTableModel) tablePenugasan.getModel();
    model.setRowCount(0);

    // Menerapkan bentuk kapsul bulat
    RoundedCellRenderer rendererBulat = new RoundedCellRenderer();
    for (int i = 0; i < tablePenugasan.getColumnCount(); i++) {
        tablePenugasan.getColumnModel().getColumn(i).setCellRenderer(rendererBulat);
    }

// --- PENGATURAN HEADER & GARIS TEBAL ---
    javax.swing.table.JTableHeader header = tablePenugasan.getTableHeader();
    header.setPreferredSize(new java.awt.Dimension(0, 50));

    javax.swing.table.DefaultTableCellRenderer perwajahanHeader = new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            // Paksa warna background dan teks
            c.setBackground(new java.awt.Color(245, 235, 215));
            c.setForeground(java.awt.Color.BLACK);
            c.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 12));
            ((javax.swing.JLabel) c).setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
            
            
            return c;
        }
    };

    // Terapkan ke semua kolom di tabel
    for (int i = 0; i < tablePenugasan.getModel().getColumnCount(); i++) {
        tablePenugasan.getColumnModel().getColumn(i).setHeaderRenderer(perwajahanHeader);
    }
    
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

    // ukuran tombol 1
    Dimension size = new Dimension(100, 30);

    btnUbah.setPreferredSize(size);
    btnHapus.setPreferredSize(size);
    btnBatal.setPreferredSize(size); 

    // ukuran tombol 2
    Dimension size2 = new Dimension(90, 30);

    btnSimpan.setPreferredSize(size2);
    
    
    generateIDTugas(); 
    }
    
private void generateIDTugas() {
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            String sql = "SELECT MAX(ID_Tugas) AS max_id FROM penugasan_kru";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            if (res.next()) {
                int idTerbesar = res.getInt("max_id");
                txtID.setText(String.valueOf(idTerbesar + 1));
            } else {
                txtID.setText("1"); // Jika tabel masih kosong
            }
        } catch (Exception e) {
            // Abaikan jika error saat inisialisasi awal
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
            lebarMaksimal = Math.max(lebarMaksimal, headerComp.getPreferredSize().width + 40);

            for (int row = 0; row < table.getRowCount(); row++) {
                javax.swing.table.TableCellRenderer cellRenderer = table.getCellRenderer(row, column);
                java.awt.Component cellComp = table.prepareRenderer(cellRenderer, row, column);
                lebarMaksimal = Math.max(cellComp.getPreferredSize().width + 40, lebarMaksimal);
            }

            columnModel.getColumn(column).setPreferredWidth(lebarMaksimal);
            columnModel.getColumn(column).setMinWidth(lebarMaksimal);
        }
    }
    
private void loadData() {
DefaultTableModel model = (DefaultTableModel) tablePenugasan.getModel();
        model.setRowCount(0);
        
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            
            // KUNCI RELASI: Menggabungkan 3 tabel sekaligus untuk ditampilkan
            String sql = "SELECT p.ID_Tugas, p.ID_Jadwal, j.Kode_Penerbangan, k.Nama AS Nama_Kru, k.Jabatan AS Jabatan_Kru, p.Peran_Tugas " +
                         "FROM penugasan_kru p " +
                         "JOIN jadwal_penerbangan j ON p.ID_Jadwal = j.ID_Jadwal " +
                         "JOIN kru k ON p.ID_Kru = k.ID_Kru";
                         
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getString("ID_Tugas"),
                    res.getString("ID_Jadwal"),
                    res.getString("Kode_Penerbangan"),
                    res.getString("Nama_Kru"),
                    res.getString("Jabatan_Kru"),
                    res.getString("Peran_Tugas")
                });
            }
            sesuaikanLebarKolom(tablePenugasan);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mengambil data penugasan: " + e.getMessage());
        }
}


private void tampilJadwal() {
        cbJadwal.removeAllItems();
        cbJadwal.addItem("-- Pilih Jadwal --");
        
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            
            // Ambil ID, Kode, dan Waktu dari tabel jadwal_penerbangan
            String sql = "SELECT ID_Jadwal, Kode_Penerbangan, Waktu_Berangkat FROM jadwal_penerbangan";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            while (res.next()) {
                String id = res.getString("ID_Jadwal");
                String kode = res.getString("Kode_Penerbangan");
                String waktu = res.getString("Waktu_Berangkat");
                
                // Format: "1 - SRA101 (2025-05-25 08:00)"
                cbJadwal.addItem(id + " - " + kode + " (" + waktu + ")");
            }
        } catch (Exception e) {
            System.out.println("Gagal memuat data jadwal: " + e.getMessage());
        }
    }

    private void tampilKru() {
        cbKru.removeAllItems(); 
        cbKru.addItem("-- Pilih Kru --"); 
        
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            
            // Perbaikan: Sekarang kita juga mengambil ID_Kru
            String sql = "SELECT ID_Kru, Nama, Jabatan FROM kru";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            while (res.next()) {
                String id = res.getString("ID_Kru");
                String nama = res.getString("Nama");
                String jabatan = res.getString("Jabatan");
                
                // Format: "1 - Ahmad Fauzi (Pilot)"
                cbKru.addItem(id + " - " + nama + " (" + jabatan + ")");
            }
        } catch (Exception e) {
            System.out.println("Gagal memuat data kru: " + e.getMessage());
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
        btnSimpan = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();
        cbKru = new javax.swing.JComboBox<>();
        btnHapus = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        cbJadwal = new javax.swing.JComboBox<>();
        cbTugas = new javax.swing.JComboBox<>();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablePenugasan = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Form Penugasan Kru");

        jLabel3.setText("ID Tugas");

        jLabel4.setText("ID Jadwal");

        jLabel5.setText("Kru");

        jLabel6.setText("Peran Tugas");

        txtID.setEditable(false);
        txtID.setBackground(new java.awt.Color(204, 204, 204));
        txtID.setMinimumSize(new java.awt.Dimension(64, 28));
        txtID.setPreferredSize(new java.awt.Dimension(64, 28));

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

        cbKru.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilot", "Co-Pilot", "Pramugari", "Pramugara", "Teknisi" }));
        cbKru.setMinimumSize(new java.awt.Dimension(72, 28));
        cbKru.setPreferredSize(new java.awt.Dimension(72, 28));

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

        cbJadwal.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilot", "Co-Pilot", "Pramugari", "Pramugara", "Teknisi" }));
        cbJadwal.setMinimumSize(new java.awt.Dimension(72, 28));
        cbJadwal.setPreferredSize(new java.awt.Dimension(72, 28));

        cbTugas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "CO-Pilot", "Pilot in Command (PIC)", "First Officer (FO)", "Flight Engineer", "Senior Cabin Crew", "Cabin Crew", "Teknisi Darat (Ground Technician)" }));
        cbTugas.setMinimumSize(new java.awt.Dimension(72, 28));
        cbTugas.setPreferredSize(new java.awt.Dimension(72, 28));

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
                    .addComponent(txtID, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cbKru, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cbJadwal, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cbTugas, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                .addComponent(cbJadwal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbKru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbTugas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBatal)
                    .addComponent(btnHapus)
                    .addComponent(btnUbah))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSimpan)
                .addGap(69, 69, 69))
        );

        jPanel2Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btnBatal, btnHapus, btnSimpan, btnUbah});

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setText("Data Penugasan Kru");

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

        tablePenugasan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID Tugas", "ID Jadwal", "Kode Penerbangan", "Nama Kru", "Jabatan Kru", "Peran Tugas"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablePenugasan.setSelectionBackground(new java.awt.Color(102, 204, 255));
        tablePenugasan.getTableHeader().setReorderingAllowed(false);
        tablePenugasan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablePenugasanMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablePenugasan);
        if (tablePenugasan.getColumnModel().getColumnCount() > 0) {
            tablePenugasan.getColumnModel().getColumn(0).setResizable(false);
            tablePenugasan.getColumnModel().getColumn(1).setResizable(false);
            tablePenugasan.getColumnModel().getColumn(2).setResizable(false);
            tablePenugasan.getColumnModel().getColumn(3).setResizable(false);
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
                        .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 643, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(23, Short.MAX_VALUE))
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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setText("Manajemen Armada SORA - Penugasan Kru");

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
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel7)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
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
                .addContainerGap(35, Short.MAX_VALUE))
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
            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCariActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
try {
            // Validasi jika user belum memilih ComboBox (Index 0 biasanya adalah "-- Pilih --")
            if (cbJadwal.getSelectedIndex() <= 0 || 
                cbKru.getSelectedIndex() <= 0 || 
                cbTugas.getSelectedIndex() == -1) { 
                
                javax.swing.JOptionPane.showMessageDialog(this, "Silakan lengkapi pilihan Jadwal, Kru, dan Peran Tugas terlebih dahulu!", "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Memotong teks, mengambil ID-nya saja (angka sebelum tanda strip)
            String selectedJadwal = cbJadwal.getSelectedItem().toString();
            int idJadwal = Integer.parseInt(selectedJadwal.split(" - ")[0]);
            
            String selectedKru = cbKru.getSelectedItem().toString();
            int idKru = Integer.parseInt(selectedKru.split(" - ")[0]);

            java.sql.Connection conn = koneksi.koneksiDB();
            
            String sql = "INSERT INTO penugasan_kru (ID_Jadwal, ID_Kru, Peran_Tugas, ID_Tugas) VALUES (?, ?, ?, ?)";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setInt(1, idJadwal);
            pst.setInt(2, idKru);
            pst.setString(3, cbTugas.getSelectedItem().toString());
            pst.setInt(4, Integer.parseInt(txtID.getText()));
            
            pst.execute();
            
            javax.swing.JOptionPane.showMessageDialog(this, "Sukses menyimpan data penugasan baru!");
            
            loadData();
            btnBatalActionPerformed(null); // Reset form otomatis
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
    generateIDTugas(); // Fungsi ini tetap dipanggil untuk generate ID Tugas baru
        
        // Mengembalikan pilihan combobox ke urutan pertama (paling atas)
        if (cbJadwal.getItemCount() > 0) cbJadwal.setSelectedIndex(0);
        if (cbKru.getItemCount() > 0) cbKru.setSelectedIndex(0);
        if (cbTugas.getItemCount() > 0) cbTugas.setSelectedIndex(0);
    }//GEN-LAST:event_btnBatalActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
    int barisTerpilih = tablePenugasan.getSelectedRow();
        if (barisTerpilih >= 0) {
            try {
                java.sql.Connection conn = koneksi.koneksiDB();
                String id = tablePenugasan.getValueAt(barisTerpilih, 0).toString();
                
                // Hapus data dari tabel penugasan_kru
                String sql = "DELETE FROM penugasan_kru WHERE id_tugas = ?";
                java.sql.PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, id);
                pst.execute();
                
                javax.swing.JOptionPane.showMessageDialog(this, "Data penugasan berhasil dihapus!");
                loadData();
                btnBatalActionPerformed(null);
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Gagal menghapus: " + e.getMessage());
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Pilih baris data terlebih dahulu.");
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
try {
            if (txtID.getText().trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Pilih data dari tabel terlebih dahulu untuk diubah!");
                return;
            }

            // Validasi Form Kosong
            if (cbJadwal.getSelectedIndex() <= 0 || 
                cbKru.getSelectedIndex() <= 0 || 
                cbTugas.getSelectedIndex() == -1) { 
                
                javax.swing.JOptionPane.showMessageDialog(this, "Silakan lengkapi pilihan Jadwal, Kru, dan Peran Tugas terlebih dahulu!", "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
                return;
            }

            String selectedJadwal = cbJadwal.getSelectedItem().toString();
            int idJadwal = Integer.parseInt(selectedJadwal.split(" - ")[0]);
            
            String selectedKru = cbKru.getSelectedItem().toString();
            int idKru = Integer.parseInt(selectedKru.split(" - ")[0]);

            java.sql.Connection conn = koneksi.koneksiDB();
            
            String sql = "UPDATE penugasan_kru SET ID_Jadwal = ?, ID_Kru = ?, Peran_Tugas = ? WHERE ID_Tugas = ?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setInt(1, idJadwal);
            pst.setInt(2, idKru);
            pst.setString(3, cbTugas.getSelectedItem().toString());
            pst.setInt(4, Integer.parseInt(txtID.getText()));
            
            pst.execute();
            
            javax.swing.JOptionPane.showMessageDialog(this, "Data penugasan berhasil diubah!");
            
            loadData();
            btnBatalActionPerformed(null);
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
String kataKunci = "%" + txtCari.getText().trim() + "%";
        DefaultTableModel model = (DefaultTableModel) tablePenugasan.getModel();
        model.setRowCount(0);

        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            
            // Menggunakan JOIN yang sama seperti loadData, ditambah WHERE untuk pencarian
            String sql = "SELECT p.ID_Tugas, p.ID_Jadwal, j.Kode_Penerbangan, k.Nama AS Nama_Kru, k.Jabatan AS Jabatan_Kru, p.Peran_Tugas " +
                         "FROM penugasan_kru p " +
                         "JOIN jadwal_penerbangan j ON p.ID_Jadwal = j.ID_Jadwal " +
                         "JOIN kru k ON p.ID_Kru = k.ID_Kru " +
                         "WHERE p.ID_Tugas LIKE ? OR j.Kode_Penerbangan LIKE ? OR k.Nama LIKE ? OR p.Peran_Tugas LIKE ?";
                         
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, kataKunci);
            pst.setString(2, kataKunci);
            pst.setString(3, kataKunci);
            pst.setString(4, kataKunci);
            
            java.sql.ResultSet res = pst.executeQuery();
            
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getString("ID_Tugas"),
                    res.getString("ID_Jadwal"),
                    res.getString("Kode_Penerbangan"),
                    res.getString("Nama_Kru"),
                    res.getString("Jabatan_Kru"),
                    res.getString("Peran_Tugas")
                });
            }
            
            // Panggil method ini agar kolom tidak ciut setelah pencarian
            sesuaikanLebarKolom(tablePenugasan); 
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mencari data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void tablePenugasanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablePenugasanMouseClicked
int barisTerpilih = tablePenugasan.getSelectedRow();
        
        if (barisTerpilih >= 0) {
            // 1. Set ID Tugas (Kolom 0)
            txtID.setText(tablePenugasan.getValueAt(barisTerpilih, 0).toString());
            
            // 2. Set ComboBox Jadwal (Cocokkan ID Jadwal dari Kolom 1)
            String idJadwalTabel = tablePenugasan.getValueAt(barisTerpilih, 1).toString();
            for (int i = 0; i < cbJadwal.getItemCount(); i++) {
                String itemJadwal = cbJadwal.getItemAt(i);
                // Jika isi combobox diawali dengan "ID -" maka pilih item tersebut
                if (itemJadwal.startsWith(idJadwalTabel + " -")) {
                    cbJadwal.setSelectedIndex(i);
                    break; // Berhenti mencari jika sudah ketemu
                }
            }
            
            // 3. Set ComboBox Kru (Cocokkan Nama dan Jabatan dari Kolom 3 & 4)
            String namaKru = tablePenugasan.getValueAt(barisTerpilih, 3).toString();
            String jabatanKru = tablePenugasan.getValueAt(barisTerpilih, 4).toString();
            String targetKru = " - " + namaKru + " (" + jabatanKru + ")";
            
            for (int i = 0; i < cbKru.getItemCount(); i++) {
                String itemKru = cbKru.getItemAt(i);
                // Jika isi combobox mengandung nama & jabatan tersebut, pilih itemnya
                if (itemKru.contains(targetKru)) {
                    cbKru.setSelectedIndex(i);
                    break;
                }
            }
            
            // 4. Set Peran Tugas (Kolom 5) -> Ini bisa pakai cara biasa karena teksnya persis sama
            cbTugas.setSelectedItem(tablePenugasan.getValueAt(barisTerpilih, 5).toString());
        }
    }//GEN-LAST:event_tablePenugasanMouseClicked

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
            java.util.logging.Logger.getLogger(penugasan_kru.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(penugasan_kru.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(penugasan_kru.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(penugasan_kru.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> {
         new penugasan_kru().setVisible(true);
});
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cbJadwal;
    private javax.swing.JComboBox<String> cbKru;
    private javax.swing.JComboBox<String> cbTugas;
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
    private javax.swing.JTable tablePenugasan;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtID;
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


