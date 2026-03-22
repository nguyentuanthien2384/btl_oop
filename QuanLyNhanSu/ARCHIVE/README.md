# 📦 QUẢN LÝ NHÂN SỰ CỬA HÀNG v1.0

Ứng dụng quản lý nhân sự cho cửa hàng được xây dựng bằng Java Swing và SQL Server.

---

## 🚀 Cách chạy dự án

### Từ NetBeans (Phát triển)

```bash
1. Mở project trong NetBeans
2. Nhấn F6 (Run) hoặc Shift+F11 (Clean & Build)
```

### Từ file JAR (Triển khai)

```bash
# Windows - Double click vào run.bat
# Hoặc chạy command:
java -jar QuanLyNhanSu-1.0.jar
```

---

## 📋 Yêu cầu hệ thống

- **Java JRE 8** trở lên
- **SQL Server 2012** trở lên
- **Windows 7/8/10/11**
- **RAM:** Tối thiểu 2GB

---

## 🔧 Cấu hình Database

### Tạo 2 Database:

```sql
CREATE DATABASE QLNS_CuaHang;  -- Dữ liệu nhân viên, chấm công, lương
CREATE DATABASE QLNS;          -- Dữ liệu đăng nhập
```

### Cấu hình kết nối:

Sửa file: `src/DAO/DBConnection.java`

```java
private static final String SERVER = "localhost";
private static final String USERNAME = "sa";
private static final String PASSWORD = "123456";
```

Sau khi sửa, **PHẢI Clean & Build lại** project!

---

## 📦 Đóng gói để triển khai

### Bước 1: Build project

```
NetBeans → Chuột phải vào project → Clean and Build (Shift+F11)
```

### Bước 2: Lấy file JAR

Sau khi build, file JAR nằm ở:

```
dist/
  ├── QuanLyNhanSu-1.0.jar    ← File chính
  └── lib/                     ← Thư viện (JDBC, JasperReports...)
```

### Bước 3: Đóng gói để gửi

```
1. Copy toàn bộ thư mục dist/
2. Đổi tên thành "QuanLyNhanSu_v1.0"
3. Nén thành ZIP
4. Gửi cho người dùng
```

---

## 💻 Triển khai trên máy khác

### Bước 1: Cài đặt
1. Giải nén file ZIP
2. Cài Java (nếu chưa có)
3. Cài SQL Server
4. Tạo database QLNS_CuaHang và QLNS

### Bước 2: Chạy
- **Windows:** Double-click `run.bat`
- **Command line:** `java -jar QuanLyNhanSu-1.0.jar`

---

## 🔑 Đăng nhập mặc định

Tạo tài khoản trong database QLNS:

```sql
USE QLNS;
INSERT INTO tbuser (Username, Pass, ChucVu) 
VALUES ('admin', '123456', 'Admin');
```

---

## 📚 Cấu trúc dự án

```
src/
├── BUS/          # Business Logic Layer
├── DAO/          # Data Access Layer
├── ENTITY/       # Entity/Model classes
└── UI/           # User Interface (Swing forms)
    ├── frmDangNhap.java      # Đăng nhập
    ├── frmMain.java          # Menu chính
    ├── frmNhanVienCuaHang.java
    ├── frmChamCong.java
    ├── frmHoaHong.java
    ├── frmLuongThang.java
    └── ...
```

---

## ⚠️ Lưu ý quan trọng

1. **Kết nối database:** Phải sửa `DBConnection.java` nếu server/password khác
2. **Rebuild:** Sau khi sửa code, PHẢI Clean & Build lại
3. **Thư viện:** Thư mục `lib/` phải nằm cùng cấp với file JAR
4. **Port SQL:** Mặc định 1433, nếu dùng instance: `localhost\SQLEXPRESS`

---

## 🐛 Xử lý lỗi thường gặp

### Lỗi: "Không tìm thấy hoặc không thể tải lớp chính"
- **Nguyên nhân:** Thiếu thư mục `lib/`
- **Cách fix:** Copy lại toàn bộ từ thư mục `dist/`

### Lỗi: "Lỗi kết nối database"
- **Nguyên nhân:** SQL Server chưa chạy hoặc sai cấu hình
- **Cách fix:** 
  - Kiểm tra SQL Server đang chạy
  - Kiểm tra username/password
  - Kiểm tra database đã tạo chưa

---

## 📞 Hỗ trợ

Nếu gặp vấn đề, kiểm tra:
- Java đã cài: `java -version`
- SQL Server đã chạy: Services → SQL Server
- File log trong console

---

**Phiên bản:** 1.0  
**Ngày cập nhật:** January 2026
