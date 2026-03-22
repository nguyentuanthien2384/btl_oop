# HƯỚNG DẪN CHẠY FILE SQL

## Cách 1: Sử dụng SQL Server Management Studio (SSMS)

1. **Mở SQL Server Management Studio**
   - Kết nối đến SQL Server của bạn (thường là `localhost` hoặc `.\SQLEXPRESS`)

2. **Mở file SQL**
   - File > Open > File...
   - Chọn file `store_hr_management.sql`

3. **Chạy script**
   - Nhấn F5 hoặc click nút Execute (▶)
   - Đợi script chạy xong

4. **Kiểm tra kết quả**
   - Trong Object Explorer, refresh Databases
   - Bạn sẽ thấy database `QLNS_CuaHang` đã được tạo
   - Mở rộng database để xem các bảng đã được tạo

## Cách 2: Sử dụng Command Line (sqlcmd)

```bash
sqlcmd -S localhost -U sa -P 123456 -i store_hr_management.sql
```

## Cách 3: Sử dụng PowerShell

```powershell
Invoke-Sqlcmd -ServerInstance "localhost" -Database "master" -Username "sa" -Password "123456" -InputFile "store_hr_management.sql"
```

## Kiểm tra Database đã được tạo

Sau khi chạy script, kiểm tra bằng cách:

```sql
USE QLNS_CuaHang
GO

-- Kiểm tra các bảng
SELECT TABLE_NAME 
FROM INFORMATION_SCHEMA.TABLES 
WHERE TABLE_TYPE = 'BASE TABLE'
ORDER BY TABLE_NAME
GO

-- Kiểm tra dữ liệu mẫu
SELECT * FROM TblCuaHang
SELECT * FROM TblBoPhan
SELECT * FROM TblCaLamViec
SELECT * FROM TblBangLuong
SELECT * FROM TblUser
GO
```

## Lưu ý quan trọng

1. **Quyền truy cập**: Đảm bảo user `sa` có quyền tạo database
   - Nếu không có quyền, có thể chạy với quyền Administrator hoặc dùng user khác có quyền `dbcreator`

2. **Port SQL Server**: Mặc định là 1433
   - Nếu SQL Server chạy trên port khác, cần cập nhật connection string trong các DAO

3. **Authentication**: 
   - Script mặc định dùng SQL Server Authentication (sa/123456)
   - Nếu dùng Windows Authentication, cần sửa connection string trong các DAO

4. **Nếu database đã tồn tại**: 
   - Script sẽ tự động xóa database cũ và tạo lại
   - **CẢNH BÁO**: Tất cả dữ liệu cũ sẽ bị mất!

## Sửa lỗi "Cannot open database"

Nếu gặp lỗi "Cannot open database QLNS_CuaHang requested by the login":

1. **Kiểm tra database đã được tạo chưa:**
   ```sql
   SELECT name FROM sys.databases WHERE name = 'QLNS_CuaHang'
   ```

2. **Nếu chưa có, chạy lại script SQL**

3. **Kiểm tra quyền truy cập:**
   ```sql
   USE QLNS_CuaHang
   GO
   -- Nếu chạy được dòng này thì database đã tồn tại và có quyền truy cập
   ```

4. **Kiểm tra connection string trong các DAO:**
   - Đảm bảo tên database đúng: `QLNS_CuaHang`
   - Đảm bảo username/password đúng
   - Đảm bảo server và port đúng

## Cấu hình Connection String

Nếu thông tin kết nối khác, cần cập nhật trong tất cả các file DAO:

**Tìm và thay thế:**
```java
jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;username=sa;password=123456
```

**Hoặc sử dụng DBConnection.java:**
- Mở file `ARCHIVE/src/DAO/DBConnection.java`
- Sửa các hằng số:
  ```java
  private static final String SERVER = "localhost";
  private static final String PORT = "1433";
  private static final String DATABASE = "QLNS_CuaHang";
  private static final String USERNAME = "sa";
  private static final String PASSWORD = "123456";
  ```

## Troubleshooting

### Lỗi: "Login failed for user 'sa'"
- Kiểm tra SQL Server có bật SQL Server Authentication không
- Kiểm tra password có đúng không
- Thử đổi password: `ALTER LOGIN sa WITH PASSWORD = '123456';`

### Lỗi: "Cannot connect to server"
- Kiểm tra SQL Server có đang chạy không
- Kiểm tra SQL Server Browser có đang chạy không
- Kiểm tra firewall có chặn port 1433 không

### Lỗi: "Database already exists"
- Script đã tự động xử lý bằng cách xóa database cũ
- Nếu vẫn lỗi, có thể database đang được sử dụng, cần đóng tất cả kết nối





