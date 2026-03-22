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
import ENTITY.LuongThangCuaHang;

/**
 *
 * @author System
 */
public class LuongThangCuaHangDAO {

    private static Connection conn;

    public static ArrayList<LuongThangCuaHang> luongThangList() {
        ArrayList<LuongThangCuaHang> luongThangList = new ArrayList<>();
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM TblLuongThang ORDER BY Nam DESC, Thang DESC, MaNV");
            ResultSet rs = ps.executeQuery();
            LuongThangCuaHang lt;
            while (rs.next()) {
                lt = new LuongThangCuaHang(
                        rs.getString("MaNV"),
                        rs.getString("Thang"),
                        rs.getString("Nam"),
                        rs.getString("MaLuong"),
                        rs.getString("LuongCoBan"),
                        rs.getString("SoNgayCong"),
                        rs.getString("SoNgayNghi"),
                        rs.getString("SoGioTangCa"),
                        rs.getString("TienTangCa"),
                        rs.getString("PhuCap"),
                        rs.getString("HoaHong"),
                        rs.getString("KhauTru"),
                        rs.getString("TongLuong"),
                        rs.getString("GhiChu")
                );
                luongThangList.add(lt);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return luongThangList;
    }

    public static void getCBNhanVien(JComboBox nhanVien) {
        try {
            nhanVien.removeAllItems(); // Xóa dữ liệu cũ trước khi load mới
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT MaNV, HoTen FROM TblNhanVien WHERE TrangThai='Đang làm việc' ORDER BY MaNV");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                nhanVien.addItem(rs.getString("MaNV") + " - " + rs.getString("HoTen"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void Them(String maNV, String thang, String nam, String maLuong, String luongCoBan,
            String soNgayCong, String soNgayNghi, String soGioTangCa, String tienTangCa,
            String phuCap, String hoaHong, String khauTru, String tongLuong, String ghiChu) {
        try {
            // Extract MaNV if format is "MaNV - HoTen"
            String maNVFinal = maNV;
            if (maNV.contains(" - ")) {
                maNVFinal = maNV.split(" - ")[0].trim();
            }
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement psCheck = conn.prepareStatement("SELECT COUNT(*) AS SL FROM TblLuongThang WHERE MaNV=?");
            psCheck.setString(1, maNVFinal);
            ResultSet rsCheck = psCheck.executeQuery();
            if (rsCheck.next() && rsCheck.getInt("SL") > 0) {
                JOptionPane.showMessageDialog(null, "Mã nhân viên đã có lương tháng, không thể thêm mới!");
                return;
            }
            String sql = "INSERT INTO TblLuongThang(MaNV, Thang, Nam, MaLuong, LuongCoBan, SoNgayCong, "
                    + "SoNgayNghi, SoGioTangCa, TienTangCa, PhuCap, HoaHong, KhauTru, TongLuong, GhiChu) "
                    + "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maNVFinal);
            ps.setString(2, thang);
            ps.setString(3, nam);
            ps.setString(4, maLuong);
            ps.setString(5, luongCoBan);
            ps.setString(6, soNgayCong);
            ps.setString(7, soNgayNghi);
            ps.setString(8, soGioTangCa);
            ps.setString(9, tienTangCa);
            ps.setString(10, phuCap);
            ps.setString(11, hoaHong);
            ps.setString(12, khauTru);
            ps.setString(13, tongLuong);
            ps.setString(14, ghiChu);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Thêm lương tháng thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Xoa(String maNV, String thang, String nam) {
        try {
            // Extract MaNV if format is "MaNV - HoTen"
            String maNVFinal = maNV;
            if (maNV.contains(" - ")) {
                maNVFinal = maNV.split(" - ")[0].trim();
            }
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "DELETE FROM TblLuongThang WHERE MaNV=? AND Thang=? AND Nam=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maNVFinal);
            ps.setString(2, thang);
            ps.setString(3, nam);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Xóa thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Sua(String maLuong, String luongCoBan, String soNgayCong, String soNgayNghi,
            String soGioTangCa, String tienTangCa, String phuCap, String hoaHong, String khauTru,
            String tongLuong, String ghiChu, String maNV, String thang, String nam) {
        try {
            // Extract MaNV if format is "MaNV - HoTen"
            String maNVFinal = maNV;
            if (maNV.contains(" - ")) {
                maNVFinal = maNV.split(" - ")[0].trim();
            }
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "UPDATE TblLuongThang SET MaLuong=?, LuongCoBan=?, SoNgayCong=?, SoNgayNghi=?, "
                    + "SoGioTangCa=?, TienTangCa=?, PhuCap=?, HoaHong=?, KhauTru=?, TongLuong=?, GhiChu=? "
                    + "WHERE MaNV=? AND Thang=? AND Nam=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maLuong);
            ps.setString(2, luongCoBan);
            ps.setString(3, soNgayCong);
            ps.setString(4, soNgayNghi);
            ps.setString(5, soGioTangCa);
            ps.setString(6, tienTangCa);
            ps.setString(7, phuCap);
            ps.setString(8, hoaHong);
            ps.setString(9, khauTru);
            ps.setString(10, tongLuong);
            ps.setString(11, ghiChu);
            ps.setString(12, maNVFinal);
            ps.setString(13, thang);
            ps.setString(14, nam);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Cập nhật thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static boolean kiemTraLuongThang(String maNV, String thang, String nam) {
        try {
            // Extract MaNV if format is "MaNV - HoTen"
            String maNVFinal = maNV;
            if (maNV.contains(" - ")) {
                maNVFinal = maNV.split(" - ")[0].trim();
            }
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "SELECT COUNT(*) AS SL FROM TblLuongThang WHERE MaNV=? AND Thang=? AND Nam=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maNVFinal);
            ps.setString(2, thang);
            ps.setString(3, nam);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("SL") > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Tính số ngày công, số ngày nghỉ, số giờ tăng ca từ chấm công
    public static int[] tinhChamCong(String maNV, String thang, String nam) {
        int[] ketQua = new int[3]; // [SoNgayCong, SoNgayNghi, SoGioTangCa]
        try {
            String maNVFinal = maNV;
            if (maNV.contains(" - ")) {
                maNVFinal = maNV.split(" - ")[0].trim();
            }
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            
            // Tính số ngày công (Trạng thái = "Có mặt")
            String sql1 = "SELECT COUNT(*) AS SL FROM TblChamCong WHERE MaNV=? AND MONTH(Ngay)=? AND YEAR(Ngay)=? AND TrangThai='Có mặt'";
            PreparedStatement ps1 = conn.prepareStatement(sql1);
            ps1.setString(1, maNVFinal);
            ps1.setString(2, thang);
            ps1.setString(3, nam);
            ResultSet rs1 = ps1.executeQuery();
            if (rs1.next()) {
                ketQua[0] = rs1.getInt("SL");
            }
            
            // Tính số ngày nghỉ (Trạng thái = "Nghỉ phép" hoặc "Nghỉ không phép")
            String sql2 = "SELECT COUNT(*) AS SL FROM TblChamCong WHERE MaNV=? AND MONTH(Ngay)=? AND YEAR(Ngay)=? AND (TrangThai='Nghỉ phép' OR TrangThai='Nghỉ không phép')";
            PreparedStatement ps2 = conn.prepareStatement(sql2);
            ps2.setString(1, maNVFinal);
            ps2.setString(2, thang);
            ps2.setString(3, nam);
            ResultSet rs2 = ps2.executeQuery();
            if (rs2.next()) {
                ketQua[1] = rs2.getInt("SL");
            }
            
            // Tính tổng số giờ tăng ca (SoGioLam > 8)
            String sql3 = "SELECT SUM(CASE WHEN SoGioLam > 8 THEN SoGioLam - 8 ELSE 0 END) AS TongGio FROM TblChamCong WHERE MaNV=? AND MONTH(Ngay)=? AND YEAR(Ngay)=? AND TrangThai='Có mặt'";
            PreparedStatement ps3 = conn.prepareStatement(sql3);
            ps3.setString(1, maNVFinal);
            ps3.setString(2, thang);
            ps3.setString(3, nam);
            ResultSet rs3 = ps3.executeQuery();
            if (rs3.next()) {
                double tongGio = rs3.getDouble("TongGio");
                ketQua[2] = (int) Math.round(tongGio);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    // Tính tổng hoa hồng trong tháng
    public static double tinhHoaHong(String maNV, String thang, String nam) {
        try {
            String maNVFinal = maNV;
            if (maNV.contains(" - ")) {
                maNVFinal = maNV.split(" - ")[0].trim();
            }
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "SELECT SUM(TienHoaHong) AS Tong FROM TblHoaHong WHERE MaNV=? AND MONTH(Ngay)=? AND YEAR(Ngay)=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maNVFinal);
            ps.setString(2, thang);
            ps.setString(3, nam);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("Tong");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Lấy thông tin lương từ chức vụ
    public static String[] getThongTinLuong(String maNV) {
        String[] ketQua = new String[3]; // [MaLuong, LuongCoBan, PhuCap]
        try {
            String maNVFinal = maNV;
            if (maNV.contains(" - ")) {
                maNVFinal = maNV.split(" - ")[0].trim();
            }
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            
            // Lấy chức vụ của nhân viên
            String sql1 = "SELECT ChucVu FROM TblNhanVien WHERE MaNV=?";
            PreparedStatement ps1 = conn.prepareStatement(sql1);
            ps1.setString(1, maNVFinal);
            ResultSet rs1 = ps1.executeQuery();
            String chucVu = "";
            if (rs1.next()) {
                chucVu = rs1.getString("ChucVu");
            }
            
            // Lấy thông tin lương từ bảng lương
            String sql2 = "SELECT TOP 1 MaLuong, LuongCoBan, PhuCap FROM TblBangLuong WHERE ChucVu=? ORDER BY NgayNhap DESC";
            PreparedStatement ps2 = conn.prepareStatement(sql2);
            ps2.setString(1, chucVu);
            ResultSet rs2 = ps2.executeQuery();
            if (rs2.next()) {
                ketQua[0] = rs2.getString("MaLuong");
                ketQua[1] = String.valueOf(rs2.getInt("LuongCoBan"));
                ketQua[2] = String.valueOf(rs2.getInt("PhuCap"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    public static void getCBMaLuong(JComboBox maLuong) {
        try {
            maLuong.removeAllItems(); // Xóa dữ liệu cũ trước khi load mới
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT MaLuong FROM TblBangLuong ORDER BY MaLuong");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                maLuong.addItem(rs.getString("MaLuong"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

