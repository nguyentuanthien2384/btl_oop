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
import javax.swing.JOptionPane;
import ENTITY.BangLuongCuaHang;

/**
 *
 * @author System
 */
public class BangLuongCuaHangDAO {

    private static Connection conn;

    public static ArrayList<BangLuongCuaHang> bangLuongList() {
        ArrayList<BangLuongCuaHang> luongList = new ArrayList<>();
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM TblBangLuong");
            ResultSet rs = ps.executeQuery();
            BangLuongCuaHang luong;
            while (rs.next()) {
                luong = new BangLuongCuaHang(
                        rs.getString("MaLuong"),
                        rs.getString("ChucVu"),
                        rs.getString("LuongCoBan"),
                        rs.getString("PhuCap"),
                        rs.getString("HeSoLuong"),
                        rs.getString("NgayNhap"),
                        rs.getString("GhiChu")
                );
                luongList.add(luong);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return luongList;
    }

    public static void Them(String maLuong, String chucVu, String luongCoBan, String phuCap, String heSoLuong, String ngayNhap, String ghiChu) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "INSERT INTO TblBangLuong(MaLuong, ChucVu, LuongCoBan, PhuCap, HeSoLuong, NgayNhap, GhiChu) VALUES(?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maLuong);
            ps.setString(2, chucVu);
            ps.setString(3, luongCoBan);
            ps.setString(4, phuCap);
            ps.setString(5, heSoLuong);
            ps.setString(6, ngayNhap);
            ps.setString(7, ghiChu);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Thêm thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Xoa(String maLuong) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "DELETE FROM TblBangLuong WHERE MaLuong=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maLuong);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Xóa thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Sua(String chucVu, String luongCoBan, String phuCap, String heSoLuong, String ngayNhap, String ghiChu, String maLuong) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "UPDATE TblBangLuong SET ChucVu=?, LuongCoBan=?, PhuCap=?, HeSoLuong=?, NgayNhap=?, GhiChu=? WHERE MaLuong=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, chucVu);
            ps.setString(2, luongCoBan);
            ps.setString(3, phuCap);
            ps.setString(4, heSoLuong);
            ps.setString(5, ngayNhap);
            ps.setString(6, ghiChu);
            ps.setString(7, maLuong);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Cập nhật thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static String[] getThongTinLuongByMaLuong(String maLuong) {
        String[] ketQua = new String[2]; // [LuongCoBan, PhuCap]
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "SELECT LuongCoBan, PhuCap FROM TblBangLuong WHERE MaLuong=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maLuong);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                ketQua[0] = String.valueOf(rs.getInt("LuongCoBan"));
                ketQua[1] = String.valueOf(rs.getInt("PhuCap"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }
}

