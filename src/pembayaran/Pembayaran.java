/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pembayaran;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Timestamp;
import koneksi.koneksi;

 // YANG BELUM ID NYA DISINI NGGA TERHUBUNG DENGAN TABLE SQL LAIN
/**
 *
 * @author reza
 */
public class Pembayaran extends javax.swing.JFrame {
    
    /**
     * Creates new form pesawat
     */
    public Pembayaran() {
        
setTitle("Manajemen Armada SORA - Pembayaran");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 650);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 240, 230));
        
        initComponents();
        applyModernStyle();
        loadData();
        loadDataReservasi();
        
// --- UBAH BAGIAN INI ---
        if (login.usersession.getId_user() != null) {
            // Menampilkan gabungan: "ID - Nama - Role"
            String tampilan = login.usersession.getId_user() + " - " + 
                              login.usersession.getNama_pegawai() + " - " + 
                              login.usersession.getRole();
            txtIDUserKasir.setText(tampilan);
        } else {
            txtIDUserKasir.setText("1 - Admin - Administrator");
        }
    }
    
    private void applyModernStyle() {
        txtCari.putClientProperty("JComponent.roundRect", true);
        txtIDPembayaran.putClientProperty("JComponent.roundRect", true);
        cbIDReservasi.putClientProperty("JComponent.roundRect", true);
        cbMetodeBayar.putClientProperty("JComponent.roundRect", true);
        txtIDUserKasir.putClientProperty("JComponent.roundRect", true);

        txtTanggalBayar.setDateFormatString("yyyy-MM-dd HH:mm:ss");
        Component[] components = txtTanggalBayar.getComponents();
        txtTanggalBayar.removeAll();
        txtTanggalBayar.add(components[0]); 
        txtTanggalBayar.add(components[1]); 
        txtTanggalBayar.revalidate();
        txtTanggalBayar.repaint();

        btnCari.putClientProperty("JButton.buttonType", "roundRect");
        btnUbah.putClientProperty("JButton.buttonType", "roundRect");
        btnHapus.putClientProperty("JButton.buttonType", "roundRect");
        btnBatal.putClientProperty("JButton.buttonType", "roundRect");
        btnSimpan.putClientProperty("JButton.buttonType", "roundRect");

        btnSimpan.setBackground(new Color(33, 115, 211));
        btnSimpan.setForeground(Color.WHITE);
        btnBatal.setBackground(new Color(108, 117, 125)); 
        btnBatal.setForeground(Color.WHITE);           
        
        tablePembayaran.setBackground(Color.WHITE);
        tablePembayaran.setOpaque(true);
        jScrollPane1.getViewport().setBackground(Color.WHITE);
        jScrollPane1.setBackground(Color.WHITE);

        tablePembayaran.setRowHeight(35);
        tablePembayaran.setShowHorizontalLines(false);
        tablePembayaran.setShowVerticalLines(false);

        DefaultTableModel model = (DefaultTableModel) tablePembayaran.getModel();
        model.setRowCount(0);

        RoundedCellRenderer rendererBulat = new RoundedCellRenderer();
        for (int i = 0; i < tablePembayaran.getColumnCount(); i++) {
            tablePembayaran.getColumnModel().getColumn(i).setCellRenderer(rendererBulat);
        }

        javax.swing.table.JTableHeader header = tablePembayaran.getTableHeader();
        header.setBackground(new Color(245, 235, 215));
        header.setFont(new Font("SansSerif", Font.BOLD, 12));
        tablePembayaran.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 50));
        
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

        generateIDPembayaran();
    }
    
private void generateIDPembayaran() {
    try {
        java.sql.Connection conn = koneksi.koneksiDB();
        // Mencari ID terkecil yang belum ada di tabel
        String sql = "SELECT MIN(t1.id_pembayaran + 1) AS next_id " +
                     "FROM pembayaran t1 " +
                     "WHERE NOT EXISTS (SELECT 1 FROM pembayaran t2 WHERE t2.id_pembayaran = t1.id_pembayaran + 1)";
        java.sql.Statement stat = conn.createStatement();
        java.sql.ResultSet res = stat.executeQuery(sql);
        
        if (res.next() && res.getInt("next_id") != 0) {
            txtIDPembayaran.setText(String.valueOf(res.getInt("next_id")));
        } else {
            txtIDPembayaran.setText("1"); // Jika tabel kosong
        }
    } catch (Exception e) {
        txtIDPembayaran.setText("1");
    }
}

private void sesuaikanLebarKolom(javax.swing.JTable table) {
    // Ubah ke AUTO_RESIZE_ALL_COLUMNS agar tabel menyesuaikan dengan area panel
    table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
    
    javax.swing.table.TableColumnModel columnModel = table.getColumnModel();
    for (int col = 0; col < table.getColumnCount(); col++) {
        int lebarMaks = 0;
        
        // Cek lebar dari header
        javax.swing.table.TableCellRenderer headerRenderer = table.getTableHeader().getDefaultRenderer();
        Component comp = headerRenderer.getTableCellRendererComponent(table, columnModel.getColumn(col).getHeaderValue(), false, false, 0, col);
        lebarMaks = comp.getPreferredSize().width;
        
        // Cek lebar dari setiap baris data
        for (int row = 0; row < table.getRowCount(); row++) {
            Component cellComp = table.prepareRenderer(table.getCellRenderer(row, col), row, col);
            lebarMaks = Math.max(lebarMaks, cellComp.getPreferredSize().width);
        }
        
        // Tambahkan padding (50 pixel) agar tidak terlalu mepet
        columnModel.getColumn(col).setPreferredWidth(lebarMaks + 50);
    }
}
    
private void loadDataReservasi() {
        cbIDReservasi.removeAllItems();
        cbIDReservasi.addItem("- Pilih Reservasi -"); 
        
        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            java.sql.Statement stat = conn.createStatement();
            
            // Ambil ID, Kode, Email, dan Status
            String sql = "SELECT id_reservasi, kode_booking, email_pemesan, status_pembayaran FROM reservasi WHERE status_pembayaran NOT IN ('Lunas', 'Batal', 'Dibatalkan')";
            java.sql.ResultSet res = stat.executeQuery(sql);
            
            while (res.next()) {
                String id = res.getString("id_reservasi");
                String kode = res.getString("kode_booking");
                String email = res.getString("email_pemesan");
                String status = res.getString("status_pembayaran");
                
                // Gabungkan format tampilannya: "ID - Kode Booking - Email - Status"
                String tampilan = id + " - " + kode + " - " + email + " - (" + status + ")";
                cbIDReservasi.addItem(tampilan);
            }
        } catch (Exception e) {
            System.out.println("Gagal memuat data Reservasi: " + e.getMessage());
        }
    }
    
private void loadData() {
    DefaultTableModel model = (DefaultTableModel) tablePembayaran.getModel();
    model.setRowCount(0);
    
    try {
        java.sql.Connection conn = koneksi.koneksiDB();
        // JOIN agar bisa mengambil Nama_Pegawai dan Role dari tabel pengguna_sistem
        String sql = "SELECT p.*, u.nama_pegawai, u.role " +
                     "FROM pembayaran p " +
                     "JOIN pengguna_sistem u ON p.id_user = u.id_user";
        java.sql.Statement stat = conn.createStatement();
        java.sql.ResultSet res = stat.executeQuery(sql);
        
        while (res.next()) {
            // Gabungkan menjadi format: "Nama - Role"
            String detailUser = res.getString("nama_pegawai") + " - " + res.getString("role");
            
            model.addRow(new Object[]{
                res.getString("id_pembayaran"),
                res.getString("id_reservasi"),
                res.getTimestamp("tgl_bayar"),
                res.getString("metode_bayar"),
                detailUser // Menampilkan Nama - Role di tabel
            });
        }
        sesuaikanLebarKolom(tablePembayaran);
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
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
        tablePembayaran = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtIDPembayaran = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        cbMetodeBayar = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        txtIDUserKasir = new javax.swing.JTextField();
        btnHapus = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        txtTanggalBayar = new com.toedter.calendar.JDateChooser();
        jLabel6 = new javax.swing.JLabel();
        cbIDReservasi = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setText("Data Pembayaran");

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

        tablePembayaran.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID Pembayaran", "ID Reservasi", "Tanggal Bayar", "Metode Bayar", "User"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablePembayaran.getTableHeader().setReorderingAllowed(false);
        tablePembayaran.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablePembayaranMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablePembayaran);
        if (tablePembayaran.getColumnModel().getColumnCount() > 0) {
            tablePembayaran.getColumnModel().getColumn(0).setResizable(false);
            tablePembayaran.getColumnModel().getColumn(1).setResizable(false);
            tablePembayaran.getColumnModel().getColumn(2).setResizable(false);
            tablePembayaran.getColumnModel().getColumn(3).setResizable(false);
            tablePembayaran.getColumnModel().getColumn(4).setResizable(false);
        }

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 625, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel1))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Form Pembayaran");

        jLabel3.setText("ID Pembayaran");

        txtIDPembayaran.setEditable(false);
        txtIDPembayaran.setBackground(new java.awt.Color(204, 204, 204));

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

        jLabel9.setText("Tanggal Bayar");

        jLabel10.setText("Metode Bayar");

        cbMetodeBayar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tunai", "Transfer Bank", "Qris", "Kartu Kredit" }));
        cbMetodeBayar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbMetodeBayarActionPerformed(evt);
            }
        });

        jLabel5.setText("User");

        txtIDUserKasir.setEditable(false);
        txtIDUserKasir.setBackground(new java.awt.Color(204, 204, 204));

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

        txtTanggalBayar.setDateFormatString("yyyy-MM-dd HH:mm:ss");

        jLabel6.setText("ID Reservasi");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtIDPembayaran)
                            .addComponent(cbIDReservasi, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtIDUserKasir, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cbMetodeBayar, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtTanggalBayar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGap(0, 10, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(14, 14, 14))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap())))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtIDPembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                .addComponent(cbIDReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtTanggalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cbMetodeBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtIDUserKasir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHapus)
                    .addComponent(btnUbah)
                    .addComponent(btnBatal))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSimpan)
                .addGap(16, 16, 16))
        );

        jPanel2Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btnBatal, btnHapus, btnSimpan, btnUbah});

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Manajemen Armada SORA - Pembayaran");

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
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel4)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCariActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
    try {
            if (cbIDReservasi.getSelectedIndex() == 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Silakan pilih Data Reservasi terlebih dahulu!");
                return;
            }

            // 1. Ekstrak ID dari Combo Box
            // Contoh teks: "3 - BKG003 - user3@email.com - (Pending)"
            // Di-split berdasarkan " - ", hasilnya index [0] adalah "3"
            String selectedReservasi = cbIDReservasi.getSelectedItem().toString();
            String idReservasiAsli = selectedReservasi.split(" - ")[0];

            java.sql.Connection conn = koneksi.koneksiDB();
            
            // 2. Simpan Data Pembayaran
            String sql = "INSERT INTO pembayaran (id_reservasi, tgl_bayar, metode_bayar, id_user, id_pembayaran) VALUES (?, ?, ?, ?, ?)";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, idReservasiAsli); // Masukkan ID yang sudah diekstrak
            
            if (txtTanggalBayar.getDate() != null) {
                java.util.Date tanggalInput = txtTanggalBayar.getDate();
                pst.setTimestamp(2, new Timestamp(tanggalInput.getTime()));
            } else {
                pst.setNull(2, java.sql.Types.TIMESTAMP);
            }
            
            pst.setString(3, cbMetodeBayar.getSelectedItem().toString());
            String[] dataUser = txtIDUserKasir.getText().split(" - ");
            pst.setString(4, dataUser[0]); // Mengambil index 0 (yaitu ID-nya saja)
            pst.setInt(5, Integer.parseInt(txtIDPembayaran.getText()));
            
            pst.execute(); 
            
            // 3. Update Status di Tabel Reservasi
            String sqlUpdate = "UPDATE reservasi SET status_pembayaran = 'Lunas' WHERE id_reservasi = ?";
            java.sql.PreparedStatement pstUpdate = conn.prepareStatement(sqlUpdate);
            pstUpdate.setString(1, idReservasiAsli); // Gunakan ID yang sama
            pstUpdate.execute();
            
            javax.swing.JOptionPane.showMessageDialog(this, "Pembayaran berhasil disimpan!");
            
            loadData();
            generateIDPembayaran();
            loadDataReservasi(); 
            clearForm();
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        // TODO add your handling code here:
        generateIDPembayaran();
        clearForm();
    }//GEN-LAST:event_btnBatalActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
        int barisTerpilih = tablePembayaran.getSelectedRow();
        if (barisTerpilih >= 0) {
            try {
                java.sql.Connection conn = koneksi.koneksiDB();
                String id = tablePembayaran.getValueAt(barisTerpilih, 0).toString();
                String sql = "DELETE FROM pembayaran WHERE id_pembayaran = ?";
                java.sql.PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, id);
                pst.execute();
                
                javax.swing.JOptionPane.showMessageDialog(this, "Data pembayaran berhasil dihapus");
                loadData();
                generateIDPembayaran();
                clearForm();
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Gagal menghapus: " + e.getMessage());
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Pilih baris data terlebih dahulu.");
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        // TODO add your handling code here:
    try {
            if (cbIDReservasi.getSelectedItem().toString().equals("")) {
                javax.swing.JOptionPane.showMessageDialog(this, "Pilih data dari tabel terlebih dahulu untuk diubah!");
                return;
            }

            java.sql.Connection conn = koneksi.koneksiDB();
            
            String sql = "UPDATE pembayaran SET id_reservasi = ?, tgl_bayar = ?, metode_bayar = ?, id_user = ? WHERE id_pembayaran = ?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, cbIDReservasi.getSelectedItem().toString());
            
            if (txtTanggalBayar.getDate() != null) {
                java.util.Date tanggalInput = txtTanggalBayar.getDate();
                pst.setTimestamp(2, new Timestamp(tanggalInput.getTime()));
            } else {
                pst.setNull(2, java.sql.Types.TIMESTAMP);
            }
            
            pst.setString(3, cbMetodeBayar.getSelectedItem().toString());
            String[] dataUser = txtIDUserKasir.getText().split(" - ");
            pst.setString(4, dataUser[0]); // Mengambil index 0 (yaitu ID-nya saja)
            pst.setInt(5, Integer.parseInt(txtIDPembayaran.getText()));
            
            pst.execute();
            
            javax.swing.JOptionPane.showMessageDialog(this, "Data pembayaran berhasil diubah!");
           
            loadData();
            generateIDPembayaran();
            clearForm();
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        // TODO add your handling code here:
        String kataKunci = "%" + txtCari.getText() + "%";
        DefaultTableModel model = (DefaultTableModel) tablePembayaran.getModel();
        model.setRowCount(0);

        try {
            java.sql.Connection conn = koneksi.koneksiDB();
            
            String sql = "SELECT * FROM pembayaran WHERE id_pembayaran LIKE ? OR id_reservasi LIKE ? OR metode_bayar LIKE ?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, kataKunci);
            pst.setString(2, kataKunci);
            pst.setString(3, kataKunci);
            
            java.sql.ResultSet res = pst.executeQuery();
            
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getString("id_pembayaran"),
                    res.getString("id_reservasi"),
                    res.getTimestamp("tgl_bayar"),
                    res.getString("metode_bayar"),
                    res.getString("id_user")
                });
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mencari data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void cbMetodeBayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbMetodeBayarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbMetodeBayarActionPerformed

    private void tablePembayaranMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablePembayaranMouseClicked
        // TODO add your handling code here:
int barisTerpilih = tablePembayaran.getSelectedRow();
    
    if (barisTerpilih >= 0) {
        // 1. Set ID Pembayaran
        txtIDPembayaran.setText(tablePembayaran.getValueAt(barisTerpilih, 0).toString());
        
        // 2. Set ID Reservasi (Ambil langsung dari tabel tanpa mencari di ComboBox yang difilter)
        String idReservasiTabel = tablePembayaran.getValueAt(barisTerpilih, 1).toString();
        // Karena reservasi yang sudah lunas tidak ada di ComboBox, 
        // kita tambahkan dulu ke ComboBox agar bisa dipilih (atau set teks manual)
        cbIDReservasi.addItem("Data Lunas (ID: " + idReservasiTabel + ")");
        cbIDReservasi.setSelectedItem("Data Lunas (ID: " + idReservasiTabel + ")");
        
        // 3. Set Tanggal
        if(tablePembayaran.getValueAt(barisTerpilih, 2) != null) {
            txtTanggalBayar.setDate((java.util.Date) tablePembayaran.getValueAt(barisTerpilih, 2));
        } else {
            txtTanggalBayar.setDate(null);
        }
        
        // 4. Set Metode Bayar
        cbMetodeBayar.setSelectedItem(tablePembayaran.getValueAt(barisTerpilih, 3).toString());
        
        // 5. Set User (Nama - Role) dari tabel
        txtIDUserKasir.setText(tablePembayaran.getValueAt(barisTerpilih, 4).toString());
    }
    
    }//GEN-LAST:event_tablePembayaranMouseClicked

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
        txtTanggalBayar.setDate(null);
        cbMetodeBayar.setSelectedIndex(0);
        if (login.usersession.getId_user() != null) {
        String tampilan = login.usersession.getId_user() + " - " + login.usersession.getNama_pegawai() + " - " + login.usersession.getRole();
        txtIDUserKasir.setText(tampilan);
        } else {
        txtIDUserKasir.setText("1 - Admin - Administrator");
        }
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
            java.util.logging.Logger.getLogger(Pembayaran.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Pembayaran.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Pembayaran.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Pembayaran.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> {
             new Pembayaran().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cbIDReservasi;
    private javax.swing.JComboBox<String> cbMetodeBayar;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablePembayaran;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtIDPembayaran;
    private javax.swing.JTextField txtIDUserKasir;
    private com.toedter.calendar.JDateChooser txtTanggalBayar;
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


