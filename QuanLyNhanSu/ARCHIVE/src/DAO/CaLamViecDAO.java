/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import ENTITY.CaLamViec;

/**
 *
 * @author System
 */
public class CaLamViecDAO {

    private static Connection conn;

    public static ArrayList<CaLamViec> caLamViecList() {
        ArrayList<CaLamViec> caList = new ArrayList<>();
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM TblCaLamViec");
            ResultSet rs = ps.executeQuery();
            CaLamViec ca;
            while (rs.next()) {
                ca = new CaLamViec(
                        rs.getString("MaCa"),
                        rs.getString("TenCa"),
                        rs.getString("GioBatDau"),
                        rs.getString("GioKetThuc"),
                        rs.getString("GhiChu")
                );
                caList.add(ca);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return caList;
    }

    public static void Them(String maCa, String tenCa, String gioBatDau, String gioKetThuc, String ghiChu) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "INSERT INTO TblCaLamViec(MaCa, TenCa, GioBatDau, GioKetThuc, GhiChu) VALUES(?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maCa);
            ps.setString(2, tenCa);
            ps.setString(3, gioBatDau);
            ps.setString(4, gioKetThuc);
            ps.setString(5, ghiChu);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Thêm thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Xoa(String maCa) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "DELETE FROM TblCaLamViec WHERE MaCa=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maCa);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Xóa thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Sua(String tenCa, String gioBatDau, String gioKetThuc, String ghiChu, String maCa) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "UPDATE TblCaLamViec SET TenCa=?, GioBatDau=?, GioKetThuc=?, GhiChu=? WHERE MaCa=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, tenCa);
            ps.setString(2, gioBatDau);
            ps.setString(3, gioKetThuc);
            ps.setString(4, ghiChu);
            ps.setString(5, maCa);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Cập nhật thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }
}

