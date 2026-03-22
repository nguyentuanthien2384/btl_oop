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
import javax.swing.JTextField;
import com.toedter.calendar.JDateChooser;
import ENTITY.ChamCongCuaHang;

/**
 *
 * @author System
 */
public class ChamCongCuaHangDAO {

    private static Connection conn;

    public static ArrayList<ChamCongCuaHang> chamCongList() {
        ArrayList<ChamCongCuaHang> chamCongList = new ArrayList<>();
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM TblChamCong ORDER BY Ngay DESC, MaNV");
            ResultSet rs = ps.executeQuery();
            ChamCongCuaHang cc;
            while (rs.next()) {
                cc = new ChamCongCuaHang(
                        rs.getString("MaNV"),
                        rs.getString("Ngay"),
                        rs.getString("MaCa"),
                        rs.getString("GioVao"),
                        rs.getString("GioRa"),
                        rs.getString("SoGioLam"),
                        rs.getString("TrangThai"),
                        rs.getString("GhiChu")
                );
                chamCongList.add(cc);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return chamCongList;
    }

    public static void getCBNhanVien(JComboBox nhanVien) {
        try {
            nhanVien.removeAllItems(); // Xóa dữ liệu cũ trước khi load mới
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT MaNV FROM TblNhanVien WHERE TrangThai='Đang làm việc' ORDER BY MaNV");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                // Hiển thị giống form nhân viên: chỉ MaNV, không kèm họ tên
                nhanVien.addItem(rs.getString("MaNV"));
            }
            // Chọn mặc định mục đầu tiên nếu có dữ liệu
            if (nhanVien.getItemCount() > 0) {
                nhanVien.setSelectedIndex(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getCBCaLamViec(JComboBox caLamViec) {
        try {
            caLamViec.removeAllItems(); // Xóa dữ liệu cũ trước khi load mới
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT MaCa FROM TblCaLamViec ORDER BY MaCa");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                caLamViec.addItem(rs.getString("MaCa"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void Them(String maNV, String ngay, String maCa, String gioVao, String gioRa,
            String soGioLam, String trangThai, String ghiChu) {
        try {
            // Extract MaNV if format is "MaNV - HoTen"
            String maNVFinal = maNV;
            if (maNV.contains(" - ")) {
                maNVFinal = maNV.split(" - ")[0].trim();
            }
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement psCheck = conn.prepareStatement("SELECT COUNT(*) AS SL FROM TblChamCong WHERE MaNV=?");
            psCheck.setString(1, maNVFinal);
            ResultSet rsCheck = psCheck.executeQuery();
            if (rsCheck.next() && rsCheck.getInt("SL") > 0) {
                JOptionPane.showMessageDialog(null, "Mã nhân viên đã có chấm công, không thể thêm mới!");
                return;
            }
            String sql = "INSERT INTO TblChamCong(MaNV, Ngay, MaCa, GioVao, GioRa, SoGioLam, TrangThai, GhiChu) "
                    + "VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maNVFinal);
            ps.setString(2, ngay);
            ps.setString(3, maCa);
            ps.setString(4, gioVao);
            ps.setString(5, gioRa);
            ps.setString(6, soGioLam);
            ps.setString(7, trangThai);
            ps.setString(8, ghiChu);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Chấm công thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Xoa(String maNV, String ngay) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "DELETE FROM TblChamCong WHERE MaNV=? AND Ngay=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maNV);
            ps.setString(2, ngay);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Xóa thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Sua(String maCa, String gioVao, String gioRa, String soGioLam,
            String trangThai, String ghiChu, String maNV, String ngay) {
        try {
            // Extract MaNV if format is "MaNV - HoTen"
            String maNVFinal = maNV;
            if (maNV.contains(" - ")) {
                maNVFinal = maNV.split(" - ")[0].trim();
            }
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "UPDATE TblChamCong SET MaCa=?, GioVao=?, GioRa=?, SoGioLam=?, TrangThai=?, GhiChu=? "
                    + "WHERE MaNV=? AND Ngay=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maCa);
            ps.setString(2, gioVao);
            ps.setString(3, gioRa);
            ps.setString(4, soGioLam);
            ps.setString(5, trangThai);
            ps.setString(6, ghiChu);
            ps.setString(7, maNVFinal);
            ps.setString(8, ngay);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Cập nhật thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static boolean kiemTraChamCong(String maNV, String ngay) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "SELECT COUNT(*) AS SL FROM TblChamCong WHERE MaNV=? AND Ngay=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maNV);
            ps.setString(2, ngay);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("SL") > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}

