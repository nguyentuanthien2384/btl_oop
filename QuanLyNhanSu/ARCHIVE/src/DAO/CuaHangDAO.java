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
import ENTITY.CuaHang;

/**
 *
 * @author System
 */
public class CuaHangDAO {

    private static Connection conn;

    public static ArrayList<CuaHang> cuaHangList() {
        ArrayList<CuaHang> cuaHangList = new ArrayList<>();
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM TblCuaHang");
            ResultSet rs = ps.executeQuery();
            CuaHang ch;
            while (rs.next()) {
                ch = new CuaHang(
                        rs.getString("MaCuaHang"),
                        rs.getString("TenCuaHang"),
                        rs.getString("DiaChi"),
                        rs.getString("SDT"),
                        rs.getString("GhiChu")
                );
                cuaHangList.add(ch);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return cuaHangList;
    }

    public static void Them(String maCuaHang, String tenCuaHang, String diaChi, String sdt, String ghiChu) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "INSERT INTO TblCuaHang(MaCuaHang, TenCuaHang, DiaChi, SDT, GhiChu) VALUES(?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maCuaHang);
            ps.setString(2, tenCuaHang);
            ps.setString(3, diaChi);
            ps.setString(4, sdt);
            ps.setString(5, ghiChu);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Thêm thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Xoa(String maCuaHang) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "DELETE FROM TblCuaHang WHERE MaCuaHang=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maCuaHang);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Xóa thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Sua(String tenCuaHang, String diaChi, String sdt, String ghiChu, String maCuaHang) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "UPDATE TblCuaHang SET TenCuaHang=?, DiaChi=?, SDT=?, GhiChu=? WHERE MaCuaHang=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, tenCuaHang);
            ps.setString(2, diaChi);
            ps.setString(3, sdt);
            ps.setString(4, ghiChu);
            ps.setString(5, maCuaHang);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Cập nhật thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }
}

