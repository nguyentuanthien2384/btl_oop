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
import ENTITY.HoaHong;

/**
 *
 * @author System
 */
public class HoaHongDAO {

    private static Connection conn;

    public static ArrayList<HoaHong> hoaHongList() {
        ArrayList<HoaHong> hoaHongList = new ArrayList<>();
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM TblHoaHong ORDER BY Ngay DESC");
            ResultSet rs = ps.executeQuery();
            HoaHong hh;
            while (rs.next()) {
                hh = new HoaHong(
                        rs.getString("MaHoaHong"),
                        rs.getString("MaNV"),
                        rs.getString("Ngay"),
                        rs.getString("DoanhThu"),
                        rs.getString("TyLeHoaHong"),
                        rs.getString("TienHoaHong"),
                        rs.getString("GhiChu")
                );
                hoaHongList.add(hh);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return hoaHongList;
    }

    public static void getCBNhanVien(JComboBox nhanVien) {
        try {
            nhanVien.removeAllItems(); // Xóa dữ liệu cũ trước khi load mới
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT MaNV FROM TblNhanVien WHERE TrangThai='Đang làm' ORDER BY MaNV");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                // Hiển thị giống các form khác: chỉ mã nhân viên
                nhanVien.addItem(rs.getString("MaNV"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void Them(String maHoaHong, String maNV, String ngay, String doanhThu,
            String tyLeHoaHong, String tienHoaHong, String ghiChu) {
        try {
            // Extract MaNV if format is "MaNV - HoTen"
            String maNVFinal = maNV;
            if (maNV.contains(" - ")) {
                maNVFinal = maNV.split(" - ")[0].trim();
            }
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement psCheck = conn.prepareStatement("SELECT COUNT(*) AS SL FROM TblHoaHong WHERE MaNV=?");
            psCheck.setString(1, maNVFinal);
            ResultSet rsCheck = psCheck.executeQuery();
            if (rsCheck.next() && rsCheck.getInt("SL") > 0) {
                JOptionPane.showMessageDialog(null, "Mã nhân viên đã có hoa hồng, không thể thêm mới!");
                return;
            }
            String sql = "INSERT INTO TblHoaHong(MaHoaHong, MaNV, Ngay, DoanhThu, TyLeHoaHong, TienHoaHong, GhiChu) "
                    + "VALUES(?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maHoaHong);
            ps.setString(2, maNVFinal);
            ps.setString(3, ngay);
            ps.setString(4, doanhThu);
            ps.setString(5, tyLeHoaHong);
            ps.setString(6, tienHoaHong);
            ps.setString(7, ghiChu);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Thêm hoa hồng thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Xoa(String maHoaHong) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "DELETE FROM TblHoaHong WHERE MaHoaHong=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maHoaHong);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Xóa thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Sua(String maNV, String ngay, String doanhThu, String tyLeHoaHong,
            String tienHoaHong, String ghiChu, String maHoaHong) {
        try {
            // Extract MaNV if format is "MaNV - HoTen"
            String maNVFinal = maNV;
            if (maNV.contains(" - ")) {
                maNVFinal = maNV.split(" - ")[0].trim();
            }
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "UPDATE TblHoaHong SET MaNV=?, Ngay=?, DoanhThu=?, TyLeHoaHong=?, TienHoaHong=?, GhiChu=? WHERE MaHoaHong=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maNVFinal);
            ps.setString(2, ngay);
            ps.setString(3, doanhThu);
            ps.setString(4, tyLeHoaHong);
            ps.setString(5, tienHoaHong);
            ps.setString(6, ghiChu);
            ps.setString(7, maHoaHong);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Cập nhật thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }
}

