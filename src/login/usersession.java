/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package login;

/**
 *
 * @author NiTwo
 */
public class usersession {
    
    private static String id_user;
    private static String nama_pegawai;
    private static String role;

    public static String getId_user() {
        return id_user;
    }

    public static void setId_user(String id_user) {
        usersession.id_user = id_user;
    }

    public static String getNama_pegawai() {
        return nama_pegawai;
    }

    public static void setNama_pegawai(String nama_pegawai) {
        usersession.nama_pegawai = nama_pegawai;
    }

    public static String getRole() {
        return role;
    }

    public static void setRole(String role) {
        usersession.role = role;
    }
    
    
}
