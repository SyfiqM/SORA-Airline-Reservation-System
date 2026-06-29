/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author nofal
 */

public class koneksi {
    private static Connection mysqlkonek;
    
    public static Connection koneksiDB() {
        if (mysqlkonek == null) {
            try {
                // Konfigurasi URL, User, dan Password database XAMPP
                String url = "jdbc:mysql://localhost:3306/db_sora";
                String user = "root";
                String pass = "";
                
                // Mendaftarkan driver MySQL
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                
                // Membuat koneksi ke database
                mysqlkonek = DriverManager.getConnection(url, user, pass);
                System.out.println("Koneksi Database Berhasil!");
                
            } catch (SQLException e) {
                // Menangani error jika koneksi gagal atau driver tidak ditemukan
                System.err.println("Koneksi Gagal: " + e.getMessage());
            }
        }
        return mysqlkonek;
    }

    public static Connection getkoneksi() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}