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
import java.util.Date;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import com.toedter.calendar.JDateChooser;
import ENTITY.NhanVienCuaHang;

/**
 *
 * @author System
 */
public class NhanVienCuaHangDAO {

    private static Connection conn;

    public static ArrayList<NhanVienCuaHang> nvList() {
        ArrayList<NhanVienCuaHang> nvList = new ArrayList<>();
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM TblNhanVien");
            ResultSet rs = ps.executeQuery();
            NhanVienCuaHang nv;
            while (rs.next()) {
                nv = new NhanVienCuaHang(
                        rs.getString("MaNV"),
                        rs.getString("MaCuaHang"),
                        rs.getString("MaBoPhan"),
                        rs.getString("HoTen"),
                        rs.getString("NgaySinh"),
                        rs.getString("GioiTinh"),
                        rs.getString("CMND"),
                        rs.getString("NgayCap"),
                        rs.getString("NoiCap"),
                        rs.getString("DiaChi"),
                        rs.getString("SDT"),
                        rs.getString("Email"),
                        rs.getString("ChucVu"),
                        rs.getString("LoaiHD"),
                        rs.getString("NgayKy"),
                        rs.getString("NgayHetHan"),
                        rs.getString("NgayVaoLam"),
                        rs.getString("TrangThai"),
                        rs.getString("GhiChu")
                );
                nvList.add(nv);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return nvList;
    }

    public static void getCBCuaHang(JComboBox cuaHang) {
        try {
            cuaHang.removeAllItems(); // Xóa dữ liệu cũ trước khi load mới
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT MaCuaHang FROM TblCuaHang ORDER BY MaCuaHang");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                cuaHang.addItem(rs.getString("MaCuaHang"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getCBBoPhan(JComboBox boPhan) {
        try {
            boPhan.removeAllItems(); // Xóa dữ liệu cũ trước khi load mới
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT MaBoPhan FROM TblBoPhan ORDER BY MaBoPhan");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                boPhan.addItem(rs.getString("MaBoPhan"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void Moi(JComboBox maCuaHang, JComboBox maBoPhan, JTextField maNV, JTextField hoTen,
            JDateChooser ngaySinh, JComboBox gioiTinh, JTextField CMND, JDateChooser ngayCap, JTextField noiCap,
            JTextField diaChi, JTextField sdt, JTextField email, JComboBox chucVu, JComboBox loaiHD,
            JDateChooser ngayKy, JDateChooser ngayHetHan, JDateChooser ngayVaoLam, JComboBox trangThai, JTextField ghiChu) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            
            // Lấy mã nhân viên lớn nhất có format NVxxx
            PreparedStatement ps = conn.prepareStatement("SELECT TOP 1 MaNV FROM TblNhanVien WHERE MaNV LIKE 'NV%' ORDER BY CAST(SUBSTRING(MaNV, 3, LEN(MaNV)) AS INT) DESC");
            ResultSet rs = ps.executeQuery();
            
            int nextNum = 1;
            if (rs.next()) {
                String maxMaNV = rs.getString("MaNV");
                // Tách phần số từ mã (bỏ "NV" ở đầu)
                if (maxMaNV != null && maxMaNV.length() > 2) {
                    try {
                        String numPart = maxMaNV.substring(2); // Bỏ 2 ký tự đầu "NV"
                        nextNum = Integer.parseInt(numPart.trim()) + 1;
                    } catch (NumberFormatException e) {
                        nextNum = 1;
                    }
                }
            }
            
            // Tạo mã nhân viên mới với format NV001, NV002, ...
            String newMaNV = "NV" + String.format("%03d", nextNum);
            
            // Kiểm tra combobox có item trước khi setSelectedIndex
            if (maCuaHang.getItemCount() > 0) {
                maCuaHang.setSelectedIndex(0);
            } else {
                maCuaHang.setSelectedItem(null);
            }
            
            if (maBoPhan.getItemCount() > 0) {
                maBoPhan.setSelectedIndex(0);
            } else {
                maBoPhan.setSelectedItem(null);
            }
            
            maNV.setText(newMaNV);
            hoTen.setText("");
            
            // Set ngày hiện tại cho tất cả các trường ngày
            Date currentDate = new Date();
            ngaySinh.setDate(currentDate);
            ngaySinh.setDateFormatString("yyyy-MM-dd");
            
            if (gioiTinh.getItemCount() > 0) {
                gioiTinh.setSelectedIndex(0);
            } else {
                gioiTinh.setSelectedItem(null);
            }
            
            CMND.setText("");
            ngayCap.setDate(currentDate);
            ngayCap.setDateFormatString("yyyy-MM-dd");
            noiCap.setText("");
            diaChi.setText("");
            sdt.setText("");
            email.setText("");
            
            if (chucVu.getItemCount() > 0) {
                chucVu.setSelectedIndex(0);
            } else {
                chucVu.setSelectedItem(null);
            }
            
            if (loaiHD.getItemCount() > 0) {
                loaiHD.setSelectedIndex(0);
            } else {
                loaiHD.setSelectedItem(null);
            }
            
            ngayKy.setDate(currentDate);
            ngayKy.setDateFormatString("yyyy-MM-dd");
            ngayHetHan.setDate(currentDate);
            ngayHetHan.setDateFormatString("yyyy-MM-dd");
            ngayVaoLam.setDate(currentDate);
            ngayVaoLam.setDateFormatString("yyyy-MM-dd");
            
            if (trangThai.getItemCount() > 0) {
                trangThai.setSelectedIndex(0);
            } else {
                trangThai.setSelectedItem(null);
            }
            
            ghiChu.setText("");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Them(String maCuaHang, String maBoPhan, String maNV, String hoTen, String ngaySinh,
            String gioiTinh, String CMND, String ngayCap, String noiCap, String diaChi, String sdt,
            String email, String chucVu, String loaiHD, String ngayKy, String ngayHetHan,
            String ngayVaoLam, String trangThai, String ghiChu) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            
            PreparedStatement psCheck = conn.prepareStatement("SELECT COUNT(*) AS SL FROM TblNhanVien WHERE MaNV=?");
            psCheck.setString(1, maNV);
            ResultSet rsCheck = psCheck.executeQuery();
            if (rsCheck.next() && rsCheck.getInt("SL") > 0) {
                JOptionPane.showMessageDialog(null, "Mã nhân viên đã tồn tại!");
                return;
            }

            String sql = "INSERT INTO TblNhanVien(MaCuaHang, MaBoPhan, MaNV, HoTen, NgaySinh, GioiTinh, CMND, "
                    + "NgayCap, NoiCap, DiaChi, SDT, Email, ChucVu, LoaiHD, NgayKy, NgayHetHan, NgayVaoLam, TrangThai, GhiChu) "
                    + "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maCuaHang);
            ps.setString(2, maBoPhan);
            ps.setString(3, maNV);
            ps.setString(4, hoTen);
            ps.setString(5, ngaySinh);
            ps.setString(6, gioiTinh);
            ps.setString(7, CMND);
            ps.setString(8, ngayCap);
            ps.setString(9, noiCap);
            ps.setString(10, diaChi);
            ps.setString(11, sdt);
            ps.setString(12, email);
            ps.setString(13, chucVu);
            ps.setString(14, loaiHD);
            ps.setString(15, ngayKy);
            ps.setString(16, ngayHetHan);
            ps.setString(17, ngayVaoLam);
            ps.setString(18, trangThai);
            ps.setString(19, ghiChu);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Thêm thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Xoa(String maNV) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "DELETE FROM TblNhanVien WHERE MaNV=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maNV);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Xóa thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Sua(String maCuaHang, String maBoPhan, String hoTen, String ngaySinh,
            String gioiTinh, String CMND, String ngayCap, String noiCap, String diaChi, String sdt,
            String email, String chucVu, String loaiHD, String ngayKy, String ngayHetHan,
            String ngayVaoLam, String trangThai, String ghiChu, String maNV) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "UPDATE TblNhanVien SET MaCuaHang=?, MaBoPhan=?, HoTen=?, NgaySinh=?, GioiTinh=?, "
                    + "CMND=?, NgayCap=?, NoiCap=?, DiaChi=?, SDT=?, Email=?, ChucVu=?, LoaiHD=?, "
                    + "NgayKy=?, NgayHetHan=?, NgayVaoLam=?, TrangThai=?, GhiChu=? WHERE MaNV=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maCuaHang);
            ps.setString(2, maBoPhan);
            ps.setString(3, hoTen);
            ps.setString(4, ngaySinh);
            ps.setString(5, gioiTinh);
            ps.setString(6, CMND);
            ps.setString(7, ngayCap);
            ps.setString(8, noiCap);
            ps.setString(9, diaChi);
            ps.setString(10, sdt);
            ps.setString(11, email);
            ps.setString(12, chucVu);
            ps.setString(13, loaiHD);
            ps.setString(14, ngayKy);
            ps.setString(15, ngayHetHan);
            ps.setString(16, ngayVaoLam);
            ps.setString(17, trangThai);
            ps.setString(18, ghiChu);
            ps.setString(19, maNV);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Chỉnh sửa thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }
}

