# HỆ THỐNG QUẢN LÝ NHÂN SỰ CHO CỬA HÀNG

## Tổng quan

Dự án này được phát triển từ hệ thống quản lý nhân sự công ty để phù hợp với mô hình quản lý nhân sự cho cửa hàng bán lẻ.

## Thay đổi chính

### 1. Database Schema
- **Tên database mới**: `QLNS_CuaHang`
- File SQL: `store_hr_management.sql`

### 2. Các bảng mới

#### TblCuaHang
- Quản lý thông tin các cửa hàng
- Các trường: MaCuaHang, TenCuaHang, DiaChi, SDT, GhiChu

#### TblBoPhan (Đã điều chỉnh)
- Bộ phận phù hợp với cửa hàng:
  - Bán hàng
  - Kho
  - Chăm sóc khách hàng

#### TblCaLamViec (MỚI)
- Quản lý ca làm việc
- Các trường: MaCa, TenCa, GioBatDau, GioKetThuc, GhiChu
- Mẫu ca: Ca sáng, Ca chiều, Ca tối, Ca full

#### TblNhanVien (Thay thế TblTTNVCoBan)
- Thông tin nhân viên cửa hàng
- Bổ sung: MaCuaHang, Email, DiaChi, SDT, NgayVaoLam, TrangThai
- Loại bỏ: MaPhong (thay bằng MaCuaHang)

#### TblChamCong (MỚI - Thay thế các bảng BangCong theo khối)
- Chấm công đơn giản hóa
- Các trường: MaNV, Ngay, MaCa, GioVao, GioRa, SoGioLam, TrangThai
- Trạng thái: Có mặt, Nghỉ phép, Nghỉ không phép, Đi muộn, Về sớm

#### TblBangLuong (Điều chỉnh)
- Bảng lương theo chức vụ
- Đơn giản hóa so với bảng cũ

#### TblLuongThang (MỚI)
- Bảng lương theo tháng của từng nhân viên
- Bao gồm: Hoa hồng, Tăng ca, Khấu trừ, Tổng lương

#### TblHoaHong (MỚI)
- Quản lý hoa hồng bán hàng
- Các trường: MaHoaHong, MaNV, Ngay, DoanhThu, TyLeHoaHong, TienHoaHong

#### TblBaoHiem (Giữ nguyên với cải tiến)
- Quản lý bảo hiểm nhân viên

### 3. Entity Classes

Các Entity mới:
- `CuaHang.java` - Entity cho cửa hàng
- `CaLamViec.java` - Entity cho ca làm việc
- `NhanVienCuaHang.java` - Entity cho nhân viên cửa hàng
- `ChamCongCuaHang.java` - Entity cho chấm công
- `LuongThangCuaHang.java` - Entity cho lương tháng
- `HoaHong.java` - Entity cho hoa hồng
- `BangLuongCuaHang.java` - Entity cho bảng lương

### 4. DAO Classes

Các DAO mới:
- `CuaHangDAO.java`
- `CaLamViecDAO.java`
- `NhanVienCuaHangDAO.java`
- `ChamCongCuaHangDAO.java`
- `BangLuongCuaHangDAO.java`
- `HoaHongDAO.java`

### 5. BUS Classes

Các BUS mới tương ứng với các DAO:
- `CuaHangBUS.java`
- `CaLamViecBUS.java`
- `NhanVienCuaHangBUS.java`
- `ChamCongCuaHangBUS.java`
- `BangLuongCuaHangBUS.java`
- `HoaHongBUS.java`

## Cài đặt

### 1. Tạo Database
```sql
-- Chạy file store_hr_management.sql trong SQL Server Management Studio
```

### 2. Cấu hình kết nối

Tất cả các DAO đều sử dụng connection string:
```java
jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;username=sa;password=123456
```

Nếu thông tin kết nối khác, cần cập nhật trong tất cả các file DAO.

## Tính năng chính

1. **Quản lý Cửa hàng**
   - Thêm, sửa, xóa thông tin cửa hàng

2. **Quản lý Nhân viên**
   - Thông tin cơ bản nhân viên
   - Phân công theo cửa hàng và bộ phận
   - Quản lý hợp đồng lao động
   - Trạng thái: Đang làm việc, Nghỉ việc, Tạm nghỉ

3. **Quản lý Ca làm việc**
   - Định nghĩa các ca làm việc
   - Thời gian bắt đầu và kết thúc

4. **Chấm công**
   - Chấm công theo ngày
   - Ghi nhận giờ vào, giờ ra
   - Tính số giờ làm việc
   - Trạng thái chấm công

5. **Quản lý Lương**
   - Bảng lương theo chức vụ
   - Lương tháng với các khoản: lương cơ bản, phụ cấp, hoa hồng, tăng ca, khấu trừ

6. **Quản lý Hoa hồng**
   - Ghi nhận doanh thu bán hàng
   - Tính hoa hồng theo tỷ lệ
   - Theo dõi hoa hồng theo nhân viên và ngày

7. **Bảo hiểm**
   - Quản lý thông tin bảo hiểm nhân viên

## Khác biệt so với hệ thống cũ

1. **Đơn giản hóa cấu trúc**: 
   - Loại bỏ các khối phức tạp (KhoiDieuHanh, KhoiSanXuat, KhoiVanChuyen, KhoiVanPhong)
   - Thay bằng hệ thống chấm công đơn giản theo ngày

2. **Phù hợp với cửa hàng**:
   - Quản lý theo cửa hàng thay vì phòng ban
   - Hỗ trợ ca làm việc linh hoạt
   - Quản lý hoa hồng bán hàng

3. **Bổ sung tính năng**:
   - Email, địa chỉ, số điện thoại nhân viên
   - Trạng thái nhân viên (Đang làm việc/Nghỉ việc/Tạm nghỉ)
   - Ngày vào làm

## Lưu ý

- Cần cập nhật connection string trong tất cả các DAO nếu thông tin database khác
- File SQL script cần được chạy để tạo database và các bảng
- Các form UI cần được phát triển dựa trên các BUS/DAO đã tạo
- Có thể cần điều chỉnh các form cũ để phù hợp với cấu trúc mới

## Phát triển tiếp theo

Các form UI cần được tạo:
1. Form quản lý Cửa hàng
2. Form quản lý Nhân viên (cập nhật từ form cũ)
3. Form quản lý Ca làm việc
4. Form Chấm công
5. Form quản lý Lương
6. Form quản lý Hoa hồng
7. Form báo cáo

