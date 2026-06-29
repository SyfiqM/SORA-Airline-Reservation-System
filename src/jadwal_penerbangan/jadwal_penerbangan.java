/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package jadwal_penerbangan;

import java.text.NumberFormat;
import java.util.Locale;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Timestamp;
import koneksi.koneksi;
/**
 *
 * @author nofal
 */
public class jadwal_penerbangan extends javax.swing.JFrame {
    
    // Variabel untuk menyimpan master data bandara dan mencegah looping event
    private java.util.ArrayList<String> listBandara = new java.util.ArrayList<>();
    private boolean isUpdatingCombo = false;
    /**
     * Creates new form pesawat
     */
    public jadwal_penerbangan() {
        setTitle("Manajemen Armada SORA - Jadwal Penerbangan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1150, 750);
        getContentPane().setBackground(new Color(245, 240, 230));
        
        initComponents();
        applyModernStyle();
        loadData();
        loadDataBandara();
        loadDataPesawat();
        setLocationRelativeTo(null);
    }
    
    private void applyModernStyle() {
        txtCari.putClientProperty("JComponent.roundRect", true);
        txtIDJadwal.putClientProperty("JComponent.roundRect", true);
        txtKodePenerbangan.putClientProperty("JComponent.roundRect", true);
        cbPesawat.putClientProperty("JComponent.roundRect", true);
        cbBandaraAsal.putClientProperty("JComponent.roundRect", true);
        cbBandaraTujuan.putClientProperty("JComponent.roundRect", true);
        cbStatus.putClientProperty("JComponent.roundRect", true);
        txtHargaEkonomi.putClientProperty("JComponent.roundRect", true);
        txtHargaBisnis.putClientProperty("JComponent.roundRect", true);

        // Mengatur format tanggal dan jam, serta memindahkan logo kalender ke depan
        txtWaktuBerangkat.setDateFormatString("yyyy-MM-dd HH:mm:ss");
        Component[] components = txtWaktuBerangkat.getComponents();
        txtWaktuBerangkat.removeAll();
        txtWaktuBerangkat.add(components[0]); 
        txtWaktuBerangkat.add(components[1]); 
        txtWaktuBerangkat.revalidate();
        txtWaktuBerangkat.repaint();

        btnCari.putClientProperty("JButton.buttonType", "roundRect");
        btnUbah.putClientProperty("JButton.buttonType", "roundRect");
        btnHapus.putClientProperty("JButton.buttonType", "roundRect");
        btnBatal.putClientProperty("JButton.buttonType", "roundRect");
        btnSimpan.putClientProperty("JButton.buttonType", "roundRect");

        btnSimpan.setBackground(new Color(33, 115, 211));
        btnSimpan.setForeground(Color.WHITE);
        btnBatal.setBackground(new Color(108, 117, 125)); 
        btnBatal.setForeground(Color.WHITE);           
        
        tableJadwal.setBackground(Color.WHITE);
        tableJadwal.setOpaque(true);
        jScrollPane1.getViewport().setBackground(Color.WHITE);
        jScrollPane1.setBackground(Color.WHITE);

        tableJadwal.setRowHeight(35);
        tableJadwal.setShowHorizontalLines(false);
        tableJadwal.setShowVerticalLines(false);

        DefaultTableModel model = (DefaultTableModel) tableJadwal.getModel();
        model.setRowCount(0);

        RoundedCellRenderer rendererBulat = new RoundedCellRenderer();
        for (int i = 0; i < tableJadwal.getColumnCount(); i++) {
            tableJadwal.getColumnModel().getColumn(i).setCellRenderer(rendererBulat);
        }

        javax.swing.table.JTableHeader header = tableJadwal.getTableHeader();
        header.setBackground(new Color(245, 235, 215));
        header.setFont(new Font("SansSerif", Font.BOLD, 12));
        tableJadwal.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 50));
        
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
        
        cbBandaraAsal.addActionListener(e -> updateFilterBandara());
        cbBandaraTujuan.addActionListener(e -> updateFilterBandara());
        
        // 1. Menambahkan teks "Rp" permanen di dalam Text Field (Fitur FlatLaf)
        javax.swing.JLabel lblRpEko = new javax.swing.JLabel(" Rp ");
        lblRpEko.setForeground(Color.GRAY);
        txtHargaEkonomi.putClientProperty("JTextField.leadingComponent", lblRpEko);
        
        javax.swing.JLabel lblRpBis = new javax.swing.JLabel(" Rp ");
        lblRpBis.setForeground(Color.GRAY);
        txtHargaBisnis.putClientProperty("JTextField.leadingComponent", lblRpBis);

        // 2. Mencegah user mengetik huruf (Hanya menerima angka)
        java.awt.event.KeyAdapter hanyaAngka = new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                char c = evt.getKeyChar();
                // Jika karakter yang diketik bukan angka, abaikan
                if (!Character.isDigit(c)) {
                    evt.consume(); 
                }
            }
        };
        
        txtHargaEkonomi.addKeyListener(hanyaAngka);
        txtHargaBisnis.addKeyListener(hanyaAngka);

        generateIDJadwal();
    }
    
private void generateIDJadwal() {
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            String sql = "SELECT MAX(id_jadwal) AS max_id FROM jadwal_penerbangan";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            if (res.next()) {
                int idTerbesar = res.getInt("max_id");
                txtIDJadwal.setText(String.valueOf(idTerbesar + 1));
            } else {
                txtIDJadwal.setText("1"); // Jika tabel masih kosong
            }
        } catch (Exception e) {
            // Abaikan jika error saat inisialisasi awal
        }
    }

    
    private void loadDataBandara() {
        listBandara.clear();
        listBandara.add("- Pilih Bandara -");
        
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            // Ambil ID, Nama Bandara, dan Kota dari tabel bandara
            String sql = "SELECT id_bandara, nama_bandara, kota FROM bandara";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            while (res.next()) {
                String id = res.getString("id_bandara");
                String nama = res.getString("nama_bandara");
                String kota = res.getString("kota");
                // Gabungkan dengan format: "ID - Nama - Kota"
                listBandara.add(id + " - " + nama + " - " + kota);
            }
            
            updateFilterBandara(); // Panggil method filter untuk mengisi combo box awal
        } catch (Exception e) {
            System.out.println("Gagal memuat data Bandara: " + e.getMessage());
        }
    }

    private void updateFilterBandara() {
        if (isUpdatingCombo) return; // Cegah looping berulang
        isUpdatingCombo = true;

        Object selectedAsal = cbBandaraAsal.getSelectedItem();
        Object selectedTujuan = cbBandaraTujuan.getSelectedItem();

        cbBandaraAsal.removeAllItems();
        cbBandaraTujuan.removeAllItems();

        for (String item : listBandara) {
            // Isi combo Asal: Masukkan semua KECUALI yang sedang dipilih di Tujuan
            if (selectedTujuan == null || item.equals("- Pilih Bandara -") || !item.equals(selectedTujuan.toString())) {
                cbBandaraAsal.addItem(item);
            }
            // Isi combo Tujuan: Masukkan semua KECUALI yang sedang dipilih di Asal
            if (selectedAsal == null || item.equals("- Pilih Bandara -") || !item.equals(selectedAsal.toString())) {
                cbBandaraTujuan.addItem(item);
            }
        }

        // Kembalikan pilihan user (jika ada)
        if (selectedAsal != null) cbBandaraAsal.setSelectedItem(selectedAsal);
        if (selectedTujuan != null) cbBandaraTujuan.setSelectedItem(selectedTujuan);

        isUpdatingCombo = false;
    }
    
    private void sesuaikanLebarKolom(JTable table) {
    javax.swing.table.TableColumnModel columnModel = table.getColumnModel();

    for (int column = 0; column < table.getColumnCount(); column++) {

        int width = 50;

        javax.swing.table.TableCellRenderer headerRenderer =
                table.getTableHeader().getDefaultRenderer();

        Component headerComp =
                headerRenderer.getTableCellRendererComponent(
                        table,
                        columnModel.getColumn(column).getHeaderValue(),
                        false,
                        false,
                        0,
                        column);

        width = Math.max(width,
                headerComp.getPreferredSize().width + 25);

        for (int row = 0; row < table.getRowCount(); row++) {

            javax.swing.table.TableCellRenderer renderer =
                    table.getCellRenderer(row, column);

            Component comp =
                    table.prepareRenderer(renderer, row, column);

            width = Math.max(
                    width,
                    comp.getPreferredSize().width + 25
            );
        }

        columnModel.getColumn(column)
                   .setPreferredWidth(width);
    }

    table.setAutoResizeMode(
        JTable.AUTO_RESIZE_OFF
    );
}
    
    private void loadDataPesawat() {
        cbPesawat.removeAllItems();
        cbPesawat.addItem("- Pilih Pesawat -"); 
        
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            
            // Mengambil id, kode ekor, dan tipe dari tabel pesawat
            String sql = "SELECT id_pesawat, kode_ekor, tipe FROM pesawat";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            while (res.next()) {
                String id = res.getString("id_pesawat");
                String kodeEkor = res.getString("kode_ekor");
                String tipe = res.getString("tipe");
                
                // Gabungkan format tampilannya: "ID - Kode Ekor - Tipe Pesawat"
                String tampilan = id + " - " + kodeEkor + " - " + tipe;
                cbPesawat.addItem(tampilan);
            }
        } catch (Exception e) {
            System.out.println("Gagal memuat data Pesawat: " + e.getMessage());
        }
    }
    
    private void loadData() {
    DefaultTableModel model = (DefaultTableModel) tableJadwal.getModel();
        model.setRowCount(0);
        
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            String sql =
  "SELECT jp.id_jadwal, " +
"jp.kode_penerbangan, " +
"jp.id_pesawat, " +
"ba.nama_bandara AS asal, " +
"bt.nama_bandara AS tujuan, " +
"jp.waktu_berangkat, " +
"jp.status, " +
"jp.harga_ekonomi, " +
"jp.harga_bisnis " +
"FROM jadwal_penerbangan jp " +
"JOIN bandara ba ON jp.id_bandara_asal = ba.id_bandara " +
"JOIN bandara bt ON jp.id_bandara_tujuan = bt.id_bandara";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
NumberFormat formatRupiah =
    NumberFormat.getInstance(new Locale("id", "ID"));

while (res.next()) {

    String hargaEkonomi =
        formatRupiah.format(
            res.getLong("harga_ekonomi")
        );

    String hargaBisnis =
        formatRupiah.format(
            res.getLong("harga_bisnis")
        );

    model.addRow(new Object[]{
        res.getString("id_jadwal"),
        res.getString("kode_penerbangan"),
        res.getString("id_pesawat"),
        res.getString("asal"),
        res.getString("tujuan"),
        res.getTimestamp("waktu_berangkat"),
        res.getString("status"),
        hargaEkonomi,
        hargaBisnis
    });
}
            
                    sesuaikanLebarKolom(tableJadwal);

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

        jDateChooserBeanInfo1 = new com.toedter.calendar.JDateChooserBeanInfo();
        jDateChooserBeanInfo2 = new com.toedter.calendar.JDateChooserBeanInfo();
        jPanel4 = jPanel3 = new javax.swing.JPanel() {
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
        jLabel12 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableJadwal = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtIDJadwal = new javax.swing.JTextField();
        txtKodePenerbangan = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        txtHargaEkonomi = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txtHargaBisnis = new javax.swing.JTextField();
        cbBandaraTujuan = new javax.swing.JComboBox<>();
        cbStatus = new javax.swing.JComboBox<>();
        cbBandaraAsal = new javax.swing.JComboBox<>();
        cbPesawat = new javax.swing.JComboBox<>();
        txtWaktuBerangkat = new com.toedter.calendar.JDateChooser();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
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
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel12.setText("Manajemen Armada SORA - Jadwal Penerbangan");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Data Jadwal Penerbangan");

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

        tableJadwal.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID Jadwal", "Kode Penerbangan", "Pesawat", "Bandara Asal", "Bandara Akhir", "Berangkat", "Status", "Harga Ekonomi", "Harga Bisnis "
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tableJadwal.getTableHeader().setReorderingAllowed(false);
        tableJadwal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableJadwalMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableJadwal);
        if (tableJadwal.getColumnModel().getColumnCount() > 0) {
            tableJadwal.getColumnModel().getColumn(0).setResizable(false);
            tableJadwal.getColumnModel().getColumn(1).setResizable(false);
            tableJadwal.getColumnModel().getColumn(2).setResizable(false);
            tableJadwal.getColumnModel().getColumn(3).setResizable(false);
            tableJadwal.getColumnModel().getColumn(4).setResizable(false);
            tableJadwal.getColumnModel().getColumn(5).setResizable(false);
            tableJadwal.getColumnModel().getColumn(6).setResizable(false);
            tableJadwal.getColumnModel().getColumn(7).setResizable(false);
            tableJadwal.getColumnModel().getColumn(8).setResizable(false);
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
                            .addComponent(jLabel1)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 403, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 417, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 526, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Form Jadwal Penerbangan");

        jLabel3.setText("ID Jadwal");

        jLabel4.setText("Kode Penerbangan");

        jLabel5.setText("Pesawat");

        jLabel6.setText("Bandara Asal");

        jLabel7.setText("Bandara Tujuan");

        txtIDJadwal.setEditable(false);
        txtIDJadwal.setBackground(new java.awt.Color(204, 204, 204));
        txtIDJadwal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIDJadwalActionPerformed(evt);
            }
        });

        txtKodePenerbangan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtKodePenerbanganActionPerformed(evt);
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

        jLabel8.setText("Waktu Berangkat");

        jLabel9.setText("Status");

        jLabel10.setText("Harga Ekonomi");

        jLabel11.setText("Harga Bisnis");

        cbBandaraTujuan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbBandaraTujuanActionPerformed(evt);
            }
        });

        cbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Dijadwalkan", "Boarding", "Terbang", "Delay", "Mendarat ", "Dibatalkan" }));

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
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cbPesawat, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtIDJadwal)
                            .addComponent(txtHargaEkonomi)
                            .addComponent(txtKodePenerbangan)
                            .addComponent(txtHargaBisnis)
                            .addComponent(cbBandaraTujuan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbBandaraAsal, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel11)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel6))
                                .addGap(220, 220, 220))
                            .addComponent(txtWaktuBerangkat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(14, 14, 14))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cbStatus, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 142, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        jPanel2Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btnBatal, btnHapus, btnUbah});

        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtIDJadwal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtKodePenerbangan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbPesawat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6)
                .addGap(5, 5, 5)
                .addComponent(cbBandaraAsal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel7)
                .addGap(3, 3, 3)
                .addComponent(cbBandaraTujuan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtWaktuBerangkat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtHargaEkonomi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtHargaBisnis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBatal)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSimpan)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btnBatal, btnHapus, btnSimpan, btnUbah});

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1229, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/arrow.png"))); // NOI18N
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel12)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCariActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
        int barisTerpilih = tableJadwal.getSelectedRow();
        if (barisTerpilih >= 0) {
            try {
                java.sql.Connection conn = koneksi.koneksiDB();
                String id = tableJadwal.getValueAt(barisTerpilih, 0).toString();
                String sql = "DELETE FROM jadwal_penerbangan WHERE id_jadwal = ?";
                java.sql.PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, id);
                pst.execute();
                
                javax.swing.JOptionPane.showMessageDialog(this, "Jadwal berhasil dihapus");
                loadData();
                generateIDJadwal();
                clearForm();
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Gagal menghapus: " + e.getMessage());
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Pilih baris data terlebih dahulu.");
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
// Validasi Form Kosong
        if (txtKodePenerbangan.getText().trim().isEmpty() || 
            cbPesawat.getSelectedIndex() <= 0 || 
            cbBandaraAsal.getSelectedIndex() <= 0 || 
            cbBandaraTujuan.getSelectedIndex() <= 0 || 
            txtWaktuBerangkat.getDate() == null || 
            txtHargaEkonomi.getText().trim().isEmpty() || 
            txtHargaBisnis.getText().trim().isEmpty()) {
            
            javax.swing.JOptionPane.showMessageDialog(this, "Mohon lengkapi semua data sebelum diubah!", "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
            return; 
        }

        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            String sql = "UPDATE jadwal_penerbangan SET kode_penerbangan = ?, id_pesawat = ?, id_bandara_asal = ?, id_bandara_tujuan = ?, waktu_berangkat = ?, status = ?, harga_ekonomi = ?, harga_bisnis = ? WHERE id_jadwal = ?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, txtKodePenerbangan.getText().toUpperCase()); // Otomatis kapital
            
            String idPesawatAsli = cbPesawat.getSelectedItem().toString().split(" - ")[0];
            String idAsal = cbBandaraAsal.getSelectedItem().toString().split(" - ")[0];
            String idTujuan = cbBandaraTujuan.getSelectedItem().toString().split(" - ")[0];

            pst.setString(2, idPesawatAsli);
            pst.setString(3, idAsal);
            pst.setString(4, idTujuan);
            
            java.util.Date tanggalInput = txtWaktuBerangkat.getDate();
            pst.setTimestamp(5, new Timestamp(tanggalInput.getTime()));
            
            pst.setString(6, cbStatus.getSelectedItem().toString());
            pst.setString(7, txtHargaEkonomi.getText());
            pst.setString(8, txtHargaBisnis.getText());
            pst.setInt(9, Integer.parseInt(txtIDJadwal.getText()));
            
            pst.execute();
            javax.swing.JOptionPane.showMessageDialog(this, "Jadwal berhasil diubah!");
           
            loadData();
            generateIDJadwal();
            clearForm();
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        // TODO add your handling code here:
      String kataKunci = "%" + txtCari.getText() + "%";
        DefaultTableModel model = (DefaultTableModel) tableJadwal.getModel();
        model.setRowCount(0);

        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            String sql = "SELECT * FROM jadwal_penerbangan WHERE id_jadwal LIKE ? OR kode_penerbangan LIKE ? OR status LIKE ?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, kataKunci);
            pst.setString(2, kataKunci);
            pst.setString(3, kataKunci);
            
            java.sql.ResultSet res = pst.executeQuery();
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getString("id_jadwal"),
                    res.getString("kode_penerbangan"),
                    res.getString("id_pesawat"),
                    res.getString("id_bandara_asal"),
                    res.getString("id_bandara_tujuan"),
                    res.getTimestamp("waktu_berangkat"),
                    res.getString("status"),
                    res.getString("harga_ekonomi"),
                    res.getString("harga_bisnis")
                });
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mencari data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void cbBandaraTujuanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbBandaraTujuanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbBandaraTujuanActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        // TODO add your handling code here:
        generateIDJadwal();
        clearForm();
    }//GEN-LAST:event_btnBatalActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
// Validasi Form Kosong (termasuk Combo Box dan DateChooser)
        if (txtKodePenerbangan.getText().trim().isEmpty() || 
            cbPesawat.getSelectedIndex() <= 0 || 
            cbBandaraAsal.getSelectedIndex() <= 0 || 
            cbBandaraTujuan.getSelectedIndex() <= 0 || 
            txtWaktuBerangkat.getDate() == null || 
            txtHargaEkonomi.getText().trim().isEmpty() || 
            txtHargaBisnis.getText().trim().isEmpty()) {
            
            javax.swing.JOptionPane.showMessageDialog(this, "Mohon lengkapi semua data jadwal penerbangan terlebih dahulu!", "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
            return; 
        }

        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            String sql = "INSERT INTO jadwal_penerbangan (kode_penerbangan, id_pesawat, id_bandara_asal, id_bandara_tujuan, waktu_berangkat, status, harga_ekonomi, harga_bisnis, id_jadwal) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, txtKodePenerbangan.getText().toUpperCase()); // Otomatis kapital
            
            // Ekstrak ID dari ComboBox
            String idPesawatAsli = cbPesawat.getSelectedItem().toString().split(" - ")[0];
            String idAsal = cbBandaraAsal.getSelectedItem().toString().split(" - ")[0];
            String idTujuan = cbBandaraTujuan.getSelectedItem().toString().split(" - ")[0];

            pst.setString(2, idPesawatAsli);
            pst.setString(3, idAsal);
            pst.setString(4, idTujuan);
            
            java.util.Date tanggalInput = txtWaktuBerangkat.getDate();
            pst.setTimestamp(5, new Timestamp(tanggalInput.getTime()));
            
            pst.setString(6, cbStatus.getSelectedItem().toString());
            pst.setString(7, txtHargaEkonomi.getText());
            pst.setString(8, txtHargaBisnis.getText());
            pst.setInt(9, Integer.parseInt(txtIDJadwal.getText()));
            
            pst.execute();
            javax.swing.JOptionPane.showMessageDialog(this, "Sukses menyimpan jadwal baru!");
            
            loadData();
            generateIDJadwal();
            clearForm();
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void txtKodePenerbanganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKodePenerbanganActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtKodePenerbanganActionPerformed

    private void txtIDJadwalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIDJadwalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIDJadwalActionPerformed

    private void tableJadwalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableJadwalMouseClicked
        // TODO add your handling code here:
        int barisTerpilih = tableJadwal.getSelectedRow();
        if (barisTerpilih >= 0) {
            txtIDJadwal.setText(tableJadwal.getValueAt(barisTerpilih, 0).toString());
            txtKodePenerbangan.setText(tableJadwal.getValueAt(barisTerpilih, 1).toString());
            String idPesawatTabel = tableJadwal.getValueAt(barisTerpilih, 2).toString();
            boolean pesawatDitemukan = false;
            
            // Looping untuk mencari item di combo box yang berawalan ID tersebut
            for (int i = 1; i < cbPesawat.getItemCount(); i++) {
                String itemCombo = cbPesawat.getItemAt(i);
                if (itemCombo.startsWith(idPesawatTabel + " -")) {
                    cbPesawat.setSelectedIndex(i);
                    pesawatDitemukan = true;
                    break;
                }
            }
            
            // Jika tidak ditemukan, kembalikan ke default
            if (!pesawatDitemukan) {
                cbPesawat.setSelectedIndex(0);
            }
            String idAsalTable = tableJadwal.getValueAt(barisTerpilih, 3).toString();
            String idTujuanTable = tableJadwal.getValueAt(barisTerpilih, 4).toString();

            isUpdatingCombo = true; // Matikan filter sementara agar tidak bentrok
            
            for (String item : listBandara) {
                if (item.startsWith(idAsalTable + " -")) {
                    cbBandaraAsal.setSelectedItem(item);
                }
                if (item.startsWith(idTujuanTable + " -")) {
                    cbBandaraTujuan.setSelectedItem(item);
                }
            }
            
            isUpdatingCombo = false;
            updateFilterBandara(); // Nyalakan filter kembali
            
            if(tableJadwal.getValueAt(barisTerpilih, 5) != null) {
                txtWaktuBerangkat.setDate((java.util.Date) tableJadwal.getValueAt(barisTerpilih, 5));
            } else {
                txtWaktuBerangkat.setDate(null);
            }
            
            cbStatus.setSelectedItem(tableJadwal.getValueAt(barisTerpilih, 6).toString());
            
            // PERBAIKAN: Hilangkan titik pemisah ribuan sebelum masuk ke Text Field
            String hargaEko = tableJadwal.getValueAt(barisTerpilih, 7).toString().replace(".", "");
            String hargaBis = tableJadwal.getValueAt(barisTerpilih, 8).toString().replace(".", "");
            
            txtHargaEkonomi.setText(hargaEko);
            txtHargaBisnis.setText(hargaBis);
        
    }
        
    }//GEN-LAST:event_tableJadwalMouseClicked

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
        txtKodePenerbangan.setText("");
        cbPesawat.setSelectedIndex(0);
        cbBandaraAsal.setSelectedIndex(0);
        cbBandaraTujuan.setSelectedIndex(0);
        txtWaktuBerangkat.setDate(null);
        cbStatus.setSelectedIndex(0);
        txtHargaEkonomi.setText("");
        txtHargaBisnis.setText("");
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
            java.util.logging.Logger.getLogger(jadwal_penerbangan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(jadwal_penerbangan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(jadwal_penerbangan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(jadwal_penerbangan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> {
             new jadwal_penerbangan().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cbBandaraAsal;
    private javax.swing.JComboBox<String> cbBandaraTujuan;
    private javax.swing.JComboBox<String> cbPesawat;
    private javax.swing.JComboBox<String> cbStatus;
    private javax.swing.JButton jButton1;
    private com.toedter.calendar.JDateChooserBeanInfo jDateChooserBeanInfo1;
    private com.toedter.calendar.JDateChooserBeanInfo jDateChooserBeanInfo2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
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
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableJadwal;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtHargaBisnis;
    private javax.swing.JTextField txtHargaEkonomi;
    private javax.swing.JTextField txtIDJadwal;
    private javax.swing.JTextField txtKodePenerbangan;
    private com.toedter.calendar.JDateChooser txtWaktuBerangkat;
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


