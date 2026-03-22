# CÁCH SỬ DỤNG DBConnection CLASS

## Giới thiệu

File `DBConnection.java` là lớp quản lý kết nối database tập trung, giúp:
- Quản lý kết nối database ở một nơi duy nhất
- Dễ dàng thay đổi thông tin kết nối
- Kiểm tra kết nối
- Đóng kết nối an toàn

## Cấu hình

Mở file `ARCHIVE/src/DAO/DBConnection.java` và chỉnh sửa các hằng số:

```java
private static final String SERVER = "localhost";
private static final String PORT = "1433";
private static final String DATABASE = "QLNS_CuaHang";
private static final String USERNAME = "sa";
private static final String PASSWORD = "123456";
```

## Sử dụng trong DAO

### Cách 1: Sử dụng DBConnection (Khuyến nghị)

```java
import DAO.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class NhanVienDAO {
    
    public static void Them(String maNV, String hoTen) {
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            String sql = "INSERT INTO TblNhanVien(MaNV, HoTen) VALUES(?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maNV);
            ps.setString(2, hoTen);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Thêm thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        } finally {
            DBConnection.closeConnection(conn);
        }
    }
}
```

### Cách 2: Sử dụng connection string trực tiếp (Hiện tại)

Các DAO hiện tại đang sử dụng cách này. Có thể giữ nguyên hoặc cập nhật dần sang Cách 1.

## Các phương thức có sẵn

### 1. getConnection()
Lấy kết nối đến database

```java
Connection conn = DBConnection.getConnection();
if (conn != null) {
    // Sử dụng connection
}
```

### 2. closeConnection(Connection conn)
Đóng kết nối an toàn

```java
Connection conn = DBConnection.getConnection();
try {
    // Sử dụng connection
} finally {
    DBConnection.closeConnection(conn);
}
```

### 3. testConnection()
Kiểm tra kết nối có hoạt động không

```java
if (DBConnection.testConnection()) {
    System.out.println("Kết nối thành công!");
} else {
    System.out.println("Kết nối thất bại!");
}
```

### 4. getConnectionString()
Lấy connection string để sử dụng trong các DAO cũ

```java
String connStr = DBConnection.getConnectionString();
// Sử dụng trong DriverManager.getConnection(connStr)
```

## Ví dụ hoàn chỉnh

```java
package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import ENTITY.NhanVien;

public class NhanVienDAO {
    
    public static ArrayList<NhanVien> getAll() {
        ArrayList<NhanVien> list = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM TblNhanVien");
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                NhanVien nv = new NhanVien(
                    rs.getString("MaNV"),
                    rs.getString("HoTen")
                    // ... các trường khác
                );
                list.add(nv);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        } finally {
            DBConnection.closeConnection(conn);
        }
        return list;
    }
    
    public static void Them(String maNV, String hoTen) {
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            String sql = "INSERT INTO TblNhanVien(MaNV, HoTen) VALUES(?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maNV);
            ps.setString(2, hoTen);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Thêm thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        } finally {
            DBConnection.closeConnection(conn);
        }
    }
}
```

## Lưu ý

1. Luôn đóng connection trong khối `finally` để đảm bảo connection được đóng kể cả khi có lỗi xảy ra

2. Kiểm tra `conn != null` trước khi sử dụng (hoặc DBConnection đã xử lý sẵn)

3. Nếu muốn cập nhật tất cả các DAO hiện tại sang sử dụng DBConnection, cần:
   - Import `DAO.DBConnection`
   - Thay thế `DriverManager.getConnection(...)` bằng `DBConnection.getConnection()`
   - Thêm `DBConnection.closeConnection(conn)` trong khối `finally`

## Ưu điểm của DBConnection

1. **Tập trung quản lý**: Chỉ cần thay đổi thông tin kết nối ở một nơi
2. **Dễ bảo trì**: Khi thay đổi database, chỉ cần sửa một file
3. **Kiểm tra kết nối**: Có thể test kết nối trước khi sử dụng
4. **Đóng connection an toàn**: Xử lý đóng connection một cách an toàn

