# HƯỚNG DẪN SỬ DỤNG HỆ THỐNG QUẢN LÝ NHÂN SỰ CỬA HÀNG

## Cài đặt và Cấu hình

### Bước 1: Tạo Database

1. Mở SQL Server Management Studio (SSMS)
2. Kết nối đến SQL Server của bạn
3. Mở file `store_hr_management.sql`
4. Thực thi toàn bộ script để tạo database `QLNS_CuaHang` và các bảng cần thiết

### Bước 2: Cấu hình Connection String

Nếu thông tin kết nối database của bạn khác với mặc định, cần cập nhật trong tất cả các file DAO:

- Server: `localhost:1433`
- Database: `QLNS_CuaHang`
- Username: `sa`
- Password: `123456`

Tìm và thay thế chuỗi kết nối trong các file:
```
jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;username=sa;password=123456
```

### Bước 3: Kiểm tra Thư viện

Đảm bảo các thư viện sau có trong thư mục `lib`:
- `sqljdbc42.jar` hoặc `sqlserverjdbc.jar` (JDBC Driver cho SQL Server)
- Các thư viện khác cần thiết cho dự án

## Cấu trúc Database

### Các bảng chính:

1. **TblCuaHang** - Thông tin cửa hàng
2. **TblBoPhan** - Bộ phận (Bán hàng, Kho, CSKH)
3. **TblCaLamViec** - Ca làm việc (Ca sáng, Ca chiều, Ca tối, Ca full)
4. **TblNhanVien** - Thông tin nhân viên
5. **TblChamCong** - Chấm công hàng ngày
6. **TblBangLuong** - Bảng lương theo chức vụ
7. **TblLuongThang** - Lương tháng của nhân viên
8. **TblHoaHong** - Hoa hồng bán hàng
9. **TblBaoHiem** - Bảo hiểm nhân viên
10. **TblUser** - Người dùng hệ thống

## Sử dụng các lớp BUS

### 1. Quản lý Cửa hàng (CuaHangBUS)

```java
// Thêm cửa hàng
CuaHangBUS.Them("CH001", "Cửa hàng trung tâm", "123 Đường ABC", "0123456789", "Ghi chú");

// Sửa cửa hàng
CuaHangBUS.Sua("Cửa hàng trung tâm", "123 Đường ABC", "0123456789", "Ghi chú", "CH001");

// Xóa cửa hàng
CuaHangBUS.Xoa("CH001");
```

### 2. Quản lý Bộ phận (BoPhanCuaHangBUS)

```java
// Thêm bộ phận
BoPhanCuaHangBUS.Them("BP01", "Bán hàng", "Bộ phận bán hàng");

// Sửa bộ phận
BoPhanCuaHangBUS.Sua("Bán hàng", "Bộ phận bán hàng", "BP01");

// Xóa bộ phận
BoPhanCuaHangBUS.Xoa("BP01");
```

### 3. Quản lý Ca làm việc (CaLamViecBUS)

```java
// Thêm ca làm việc
CaLamViecBUS.Them("CA01", "Ca sáng", "08:00:00", "12:00:00", "Ca sáng");

// Sửa ca làm việc
CaLamViecBUS.Sua("Ca sáng", "08:00:00", "12:00:00", "Ca sáng", "CA01");

// Xóa ca làm việc
CaLamViecBUS.Xoa("CA01");
```

### 4. Quản lý Nhân viên (NhanVienCuaHangBUS)

```java
// Load combobox
JComboBox cuaHang = new JComboBox();
JComboBox boPhan = new JComboBox();
NhanVienCuaHangBUS.getCBCuaHang(cuaHang);
NhanVienCuaHangBUS.getCBBoPhan(boPhan);

// Thêm nhân viên
NhanVienCuaHangBUS.Them(
    "CH001",           // Mã cửa hàng
    "BP01",            // Mã bộ phận
    "001",             // Mã nhân viên
    "Nguyễn Văn A",    // Họ tên
    "1990-01-01",      // Ngày sinh
    "Nam",             // Giới tính
    "123456789",       // CMND
    "2010-01-01",      // Ngày cấp
    "TP.HCM",          // Nơi cấp
    "123 Đường ABC",   // Địa chỉ
    "0123456789",      // SĐT
    "a@email.com",     // Email
    "Nhân viên bán hàng", // Chức vụ
    "HĐ lao động",     // Loại hợp đồng
    "2024-01-01",      // Ngày ký
    "2025-01-01",      // Ngày hết hạn
    "2024-01-01",      // Ngày vào làm
    "Đang làm việc",   // Trạng thái
    ""                 // Ghi chú
);

// Xóa nhân viên
NhanVienCuaHangBUS.Xoa("001");
```

### 5. Chấm công (ChamCongCuaHangBUS)

```java
// Load combobox
JComboBox nhanVien = new JComboBox();
JComboBox caLamViec = new JComboBox();
ChamCongCuaHangBUS.getCBNhanVien(nhanVien);
ChamCongCuaHangBUS.getCBCaLamViec(caLamViec);

// Kiểm tra đã chấm công chưa
boolean daChamCong = ChamCongCuaHangBUS.kiemTraChamCong("001", "2024-01-15");

// Thêm chấm công
ChamCongCuaHangBUS.Them(
    "001",             // Mã nhân viên (hoặc "001 - Nguyễn Văn A")
    "2024-01-15",      // Ngày
    "CA01",            // Mã ca
    "08:00:00",        // Giờ vào
    "17:00:00",        // Giờ ra
    "8.0",             // Số giờ làm
    "Có mặt",          // Trạng thái
    ""                 // Ghi chú
);

// Xóa chấm công
ChamCongCuaHangBUS.Xoa("001", "2024-01-15");
```

### 6. Quản lý Lương (BangLuongCuaHangBUS)

```java
// Thêm bảng lương
BangLuongCuaHangBUS.Them(
    "ML01",            // Mã lương
    "Nhân viên bán hàng", // Chức vụ
    "5000000",         // Lương cơ bản
    "500000",          // Phụ cấp
    "1.0",             // Hệ số lương
    "2024-01-01",      // Ngày nhập
    ""                 // Ghi chú
);

// Sửa bảng lương
BangLuongCuaHangBUS.Sua(
    "Nhân viên bán hàng",
    "5500000",
    "600000",
    "1.1",
    "2024-02-01",
    "",
    "ML01"
);

// Xóa bảng lương
BangLuongCuaHangBUS.Xoa("ML01");
```

### 7. Quản lý Hoa hồng (HoaHongBUS)

```java
// Load combobox nhân viên bán hàng
JComboBox nhanVien = new JComboBox();
HoaHongBUS.getCBNhanVien(nhanVien);

// Thêm hoa hồng
HoaHongBUS.Them(
    "HH001",           // Mã hoa hồng
    "001",             // Mã nhân viên (hoặc "001 - Nguyễn Văn A")
    "2024-01-15",      // Ngày
    "10000000",        // Doanh thu
    "5.0",             // Tỷ lệ hoa hồng (%)
    "500000",          // Tiền hoa hồng
    ""                 // Ghi chú
);

// Xóa hoa hồng
HoaHongBUS.Xoa("HH001");
```

## Lưu ý quan trọng

1. **Format Mã nhân viên trong Combobox**: Khi sử dụng combobox nhân viên, giá trị có thể là "001 - Nguyễn Văn A". Các phương thức BUS/DAO đã tự động xử lý để trích xuất mã nhân viên.

2. **Trạng thái Nhân viên**: 
   - "Đang làm việc"
   - "Nghỉ việc"
   - "Tạm nghỉ"

3. **Trạng thái Chấm công**:
   - "Có mặt"
   - "Nghỉ phép"
   - "Nghỉ không phép"
   - "Đi muộn"
   - "Về sớm"

4. **Định dạng ngày tháng**: Sử dụng format `yyyy-MM-dd` (ví dụ: "2024-01-15")

5. **Định dạng giờ**: Sử dụng format `HH:mm:ss` (ví dụ: "08:00:00")

## Phát triển Form UI

Khi tạo các form UI, bạn có thể tham khảo các form cũ trong thư mục `ARCHIVE/src/UI/` và điều chỉnh để sử dụng các BUS mới.

Ví dụ cấu trúc form:
```java
// Import các BUS cần thiết
import BUS.NhanVienCuaHangBUS;
import BUS.ChamCongCuaHangBUS;

// Sử dụng trong form
public class frmNhanVien extends JFrame {
    // ...
    
    private void btnThemActionPerformed() {
        // Lấy dữ liệu từ form
        // Gọi BUS để thêm
        NhanVienCuaHangBUS.Them(...);
        // Load lại dữ liệu
    }
}
```

## Gợi ý Form UI cần tạo

1. `frmCuaHang.java` - Quản lý cửa hàng
2. `frmBoPhan.java` - Quản lý bộ phận (có thể dùng lại từ form cũ, chỉ cần đổi BUS)
3. `frmCaLamViec.java` - Quản lý ca làm việc
4. `frmNhanVienCuaHang.java` - Quản lý nhân viên (cập nhật từ form cũ)
5. `frmChamCong.java` - Chấm công
6. `frmBangLuong.java` - Quản lý bảng lương
7. `frmLuongThang.java` - Tính lương tháng
8. `frmHoaHong.java` - Quản lý hoa hồng
9. `frmBaoCao.java` - Báo cáo tổng hợp

