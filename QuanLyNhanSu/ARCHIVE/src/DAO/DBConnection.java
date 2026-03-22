/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * Lớp quản lý kết nối database tập trung cho hệ thống Quản lý Nhân sự Cửa hàng
 * 
 * @author System
 */
public class DBConnection {

    // Thông tin kết nối database
    private static final String SERVER = "localhost";
    private static final String PORT = "1433";
    private static final String DATABASE_CUAHANG = "QLNS_CuaHang";
    private static final String DATABASE_QLNS = "QLNS";
    private static final String USERNAME = "sa";
    private static final String PASSWORD = "123456";

    // Connection strings
    private static final String CONNECTION_STRING_CUAHANG = 
            "jdbc:sqlserver://" + SERVER + ":" + PORT + 
            ";databaseName=" + DATABASE_CUAHANG + 
            ";username=" + USERNAME + 
            ";password=" + PASSWORD;
    
    private static final String CONNECTION_STRING_QLNS = 
            "jdbc:sqlserver://" + SERVER + ":" + PORT + 
            ";databaseName=" + DATABASE_QLNS + 
            ";username=" + USERNAME + 
            ";password=" + PASSWORD;

    /**
     * Lấy kết nối đến database QLNS_CuaHang (mặc định)
     * 
     * @return Connection object
     */
    public static Connection getConnection() {
        return getConnectionCuaHang();
    }

    /**
     * Lấy kết nối đến database QLNS_CuaHang
     * 
     * @return Connection object
     */
    public static Connection getConnectionCuaHang() {
        Connection conn = null;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection(CONNECTION_STRING_CUAHANG);
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, 
                "Không tìm thấy SQL Server Driver!\nVui lòng kiểm tra thư viện sqljdbc.jar", 
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Lỗi kết nối database QLNS_CuaHang!\n" + e.getMessage(), 
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        return conn;
    }

    /**
     * Lấy kết nối đến database QLNS
     * 
     * @return Connection object
     */
    public static Connection getConnectionQLNS() {
        Connection conn = null;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection(CONNECTION_STRING_QLNS);
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, 
                "Không tìm thấy SQL Server Driver!\nVui lòng kiểm tra thư viện sqljdbc.jar", 
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Lỗi kết nối database QLNS!\n" + e.getMessage(), 
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        return conn;
    }

    /**
     * Đóng kết nối database
     * 
     * @param conn Connection cần đóng
     */
    public static void closeConnection(Connection conn) {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Kiểm tra kết nối database có hoạt động không
     * 
     * @return true nếu kết nối thành công, false nếu không
     */
    public static boolean testConnection() {
        Connection conn = getConnection();
        if (conn != null) {
            closeConnection(conn);
            return true;
        }
        return false;
    }

    /**
     * Lấy connection string QLNS_CuaHang để sử dụng trong các DAO cũ (nếu cần)
     * 
     * @return Connection string
     */
    public static String getConnectionString() {
        return CONNECTION_STRING_CUAHANG;
    }

    /**
     * Lấy connection string QLNS để sử dụng trong các DAO cũ (nếu cần)
     * 
     * @return Connection string
     */
    public static String getConnectionStringQLNS() {
        return CONNECTION_STRING_QLNS;
    }
}
