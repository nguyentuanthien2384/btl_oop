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
import javax.swing.JTextField;
import ENTITY.QLBoPhan;

/**
 *
 * @author System
 */
public class BoPhanCuaHangDAO {

    private static Connection conn;

    public static ArrayList<QLBoPhan> bpList() {
        ArrayList<QLBoPhan> bpList = new ArrayList<>();
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM TblBoPhan");
            ResultSet rs = ps.executeQuery();
            QLBoPhan bp;
            while (rs.next()) {
                bp = new QLBoPhan(
                        rs.getString("MaBoPhan"),
                        rs.getString("TenBoPhan"),
                        rs.getString("GhiChu")
                );
                bpList.add(bp);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return bpList;
    }

    public static void Moi(JTextField maBoPhan, JTextField tenBoPhan, JTextField ghiChu) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*)+1 AS SL FROM TblBoPhan");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String rnno = rs.getString("SL");
                maBoPhan.setText("BP0" + rnno);
                tenBoPhan.setText("");
                ghiChu.setText("");
            } else {
                maBoPhan.setText("BP01");
                tenBoPhan.setText("");
                ghiChu.setText("");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    public static void Them(String maBoPhan, String tenBoPhan, String ghiChu) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "INSERT INTO TblBoPhan(MaBoPhan, TenBoPhan, GhiChu) VALUES(?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maBoPhan);
            ps.setString(2, tenBoPhan);
            ps.setString(3, ghiChu);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Thêm thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Xoa(String maBoPhan) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "DELETE FROM TblBoPhan WHERE MaBoPhan=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maBoPhan);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Xóa thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    public static void Sua(String tenBoPhan, String ghiChu, String maBoPhan) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            String sql = "UPDATE TblBoPhan SET TenBoPhan=?, GhiChu=? WHERE MaBoPhan=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, tenBoPhan);
            ps.setString(2, ghiChu);
            ps.setString(3, maBoPhan);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Cập nhật thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }
}

