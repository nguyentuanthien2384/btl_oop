# HƯỚNG DẪN TẠO CÁC FORM CÒN LẠI

## Tổng quan

Các form còn lại cần được tạo dựa trên cấu trúc của `frmCuaHang.java` và `frmBoPhan.java` đã có. Dưới đây là hướng dẫn tạo các form còn thiếu.

## Các form cần tạo

### 1. frmCaLamViec.java
**Chức năng:** Quản lý ca làm việc
**BUS/DAO:** `CaLamViecBUS`, `CaLamViecDAO`
**Các trường:**
- MaCa (tự động)
- TenCa* (bắt buộc)
- GioBatDau* (Time - bắt buộc)
- GioKetThuc* (Time - bắt buộc)
- GhiChu

**Tham khảo:** `frmCuaHang.java`

### 2. frmChamCong.java
**Chức năng:** Chấm công nhân viên
**BUS/DAO:** `ChamCongCuaHangBUS`, `ChamCongCuaHangDAO`
**Các trường:**
- MaNV (ComboBox - từ TblNhanVien)
- Ngay* (Date - bắt buộc)
- MaCa (ComboBox - từ TblCaLamViec)
- GioVao (Time)
- GioRa (Time)
- SoGioLam (tự tính)
- TrangThai* (ComboBox: Có mặt, Nghỉ phép, Nghỉ không phép, Đi muộn, Về sớm)
- GhiChu

**Lưu ý:** 
- Kiểm tra xem đã chấm công chưa bằng `ChamCongCuaHangBUS.kiemTraChamCong(maNV, ngay)`
- Tính số giờ làm từ GioVao và GioRa

**Tham khảo:** `frmQLBangCong.java` (form cũ)

### 3. frmHoaHong.java
**Chức năng:** Quản lý hoa hồng bán hàng
**BUS/DAO:** `HoaHongBUS`, `HoaHongDAO`
**Các trường:**
- MaHoaHong (tự động)
- MaNV (ComboBox - chỉ nhân viên bán hàng)
- Ngay* (Date - bắt buộc)
- DoanhThu* (Decimal - bắt buộc)
- TyLeHoaHong* (Decimal % - bắt buộc)
- TienHoaHong (tự tính = DoanhThu * TyLeHoaHong / 100)
- GhiChu

**Lưu ý:** Tự động tính TienHoaHong khi nhập DoanhThu và TyLeHoaHong

**Tham khảo:** `frmCuaHang.java`

### 4. frmLuongThang.java
**Chức năng:** Tính lương tháng cho nhân viên
**BUS/DAO:** `LuongThangCuaHangBUS`, `LuongThangCuaHangDAO`
**Các trường:**
- MaNV (ComboBox)
- Thang* (int 1-12 - bắt buộc)
- Nam* (int - bắt buộc)
- MaLuong (ComboBox - từ TblBangLuong)
- LuongCoBan (tự động từ MaLuong)
- SoNgayCong (tự tính từ TblChamCong)
- SoNgayNghi (tự tính từ TblChamCong)
- SoGioTangCa (tự tính từ TblChamCong)
- TienTangCa (tự tính)
- PhuCap (tự động từ MaLuong)
- HoaHong (tự tính từ TblHoaHong trong tháng)
- KhauTru
- TongLuong (tự tính = LuongCoBan + PhuCap + TienTangCa + HoaHong - KhauTru)
- GhiChu

**Lưu ý:** 
- Form này phức tạp hơn, cần tính toán nhiều
- Kiểm tra xem đã tính lương tháng chưa bằng `LuongThangCuaHangBUS.kiemTraLuongThang(maNV, thang, nam)`
- Tự động load dữ liệu từ các bảng liên quan

**Tham khảo:** `frmLuong.java` (form cũ)

### 5. frmNhanVienCuaHang.java
**Chức năng:** Quản lý nhân viên cửa hàng
**BUS/DAO:** `NhanVienCuaHangBUS`, `NhanVienCuaHangDAO`
**Các trường:**
- MaNV (tự động)
- MaCuaHang* (ComboBox - bắt buộc)
- MaBoPhan* (ComboBox - bắt buộc)
- HoTen* (bắt buộc)
- NgaySinh* (Date - bắt buộc)
- GioiTinh* (ComboBox: Nam, Nữ - bắt buộc)
- CMND* (bắt buộc)
- NgayCap* (Date - bắt buộc)
- NoiCap* (bắt buộc)
- DiaChi
- SDT
- Email
- ChucVu* (ComboBox hoặc TextField - bắt buộc)
- LoaiHD* (bắt buộc)
- NgayKy* (Date - bắt buộc)
- NgayHetHan* (Date - bắt buộc)
- NgayVaoLam* (Date - bắt buộc)
- TrangThai* (ComboBox: Đang làm việc, Nghỉ việc, Tạm nghỉ - bắt buộc)
- GhiChu

**Lưu ý:** Form này tương tự `frmQLNhanSu.java` nhưng có thêm các trường mới

**Tham khảo:** `frmQLNhanSu.java` (form cũ)

## Cấu trúc chung của form

Tất cả các form đều có cấu trúc tương tự:

```java
package UI;

import BUS.XXXBUS;
import DAO.XXXDAO;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import ENTITY.XXX;

public class frmXXX extends javax.swing.JPanel {
    DefaultTableModel model;
    
    public frmXXX() {
        initComponents();
        model = (DefaultTableModel) jTable2.getModel();
        showData();
    }
    
    public void showData() {
        // Load dữ liệu từ DAO và hiển thị lên table
    }
    
    private void initComponents() {
        // Khởi tạo các component UI
        // - jPanel2, jPanel4, jPanel5 (form container)
        // - jPanel6 (header với background màu đậm)
        // - Các label và text field
        // - jPanel7, jPanel8 (button container)
        // - Các button: btnMoi, btnThem, btnSua, btnXoa
        // - jTable2 trong jScrollPane2
    }
    
    private void btnThemActionPerformed(...) {
        // Validate
        // Gọi BUS.Them(...)
        // Refresh table
    }
    
    private void btnSuaActionPerformed(...) {
        // Validate
        // Gọi BUS.Sua(...)
        // Refresh table
    }
    
    private void btnXoaActionPerformed(...) {
        // Confirm
        // Gọi BUS.Xoa(...)
        // Refresh table
    }
    
    private void btnMoiActionPerformed(...) {
        // Enable các field
        // Tự động tạo mã mới
        // Clear các field
    }
    
    private void jTable2MouseClicked(...) {
        // Load dữ liệu từ table vào các field
        // Enable các button
    }
}
```

## Màu sắc và Style

- Background chính: `new java.awt.Color(107, 195, 196)` (teal)
- Background header: `new java.awt.Color(3, 100, 117)` (dark teal)
- Background form: `new java.awt.Color(254, 255, 250)` (cream)
- Text color: `new java.awt.Color(3, 100, 117)` (dark teal)
- Font: `new java.awt.Font("Verdana", 0, 14)`

## Lưu ý quan trọng

1. **Validation:** Luôn kiểm tra các trường bắt buộc (có dấu *) trước khi thêm/sửa
2. **Auto-generate ID:** Sử dụng pattern tương tự `frmCuaHang.java` để tự động tạo mã
3. **ComboBox:** Load dữ liệu từ DAO vào ComboBox trong constructor
4. **Date format:** Sử dụng `JDateChooser` với format `"yyyy-MM-dd"`
5. **Time format:** Sử dụng `JTimeChooser` hoặc `JTextField` với format `"HH:mm:ss"`
6. **Table refresh:** Luôn gọi `model.setRowCount(0)` và `showData()` sau khi thêm/sửa/xóa

## Các file cần import

```java
import BUS.XXXBUS;
import DAO.XXXDAO;
import ENTITY.XXX;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import com.toedter.calendar.JDateChooser; // Nếu dùng date picker
```

## Bước tiếp theo

1. Tạo các form theo hướng dẫn trên
2. Test từng form một
3. Đảm bảo tất cả các form đều hoạt động với database `QLNS_CuaHang`
4. Cập nhật `frmMain.java` nếu cần thêm menu item

