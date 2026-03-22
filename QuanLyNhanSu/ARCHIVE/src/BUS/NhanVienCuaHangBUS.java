package BUS;

import DAO.NhanVienCuaHangDAO;
import com.toedter.calendar.JDateChooser;
import javax.swing.JComboBox;
import javax.swing.JTextField;

public class NhanVienCuaHangBUS {

    public static void getCBCuaHang(JComboBox cuaHang) {
        NhanVienCuaHangDAO.getCBCuaHang(cuaHang);
    }

    public static void getCBBoPhan(JComboBox boPhan) {
        NhanVienCuaHangDAO.getCBBoPhan(boPhan);
    }

    public static void Moi(JComboBox maCuaHang, JComboBox maBoPhan, JTextField maNV, JTextField hoTen,
            JDateChooser ngaySinh, JComboBox gioiTinh, JTextField CMND, JDateChooser ngayCap, JTextField noiCap,
            JTextField diaChi, JTextField sdt, JTextField email, JComboBox chucVu, JComboBox loaiHD,
            JDateChooser ngayKy, JDateChooser ngayHetHan, JDateChooser ngayVaoLam, JComboBox trangThai, JTextField ghiChu) {
        NhanVienCuaHangDAO.Moi(maCuaHang, maBoPhan, maNV, hoTen, ngaySinh, gioiTinh, CMND, ngayCap, noiCap,
                diaChi, sdt, email, chucVu, loaiHD, ngayKy, ngayHetHan, ngayVaoLam, trangThai, ghiChu);
    }

    public static void Them(String maCuaHang, String maBoPhan, String maNV, String hoTen, String ngaySinh,
            String gioiTinh, String CMND, String ngayCap, String noiCap, String diaChi, String sdt,
            String email, String chucVu, String loaiHD, String ngayKy, String ngayHetHan,
            String ngayVaoLam, String trangThai, String ghiChu) {
        NhanVienCuaHangDAO.Them(maCuaHang, maBoPhan, maNV, hoTen, ngaySinh, gioiTinh, CMND, ngayCap, noiCap,
                diaChi, sdt, email, chucVu, loaiHD, ngayKy, ngayHetHan, ngayVaoLam, trangThai, ghiChu);
    }

    public static void Xoa(String maNV) {
        NhanVienCuaHangDAO.Xoa(maNV);
    }

    public static void Sua(String maCuaHang, String maBoPhan, String hoTen, String ngaySinh,
            String gioiTinh, String CMND, String ngayCap, String noiCap, String diaChi, String sdt,
            String email, String chucVu, String loaiHD, String ngayKy, String ngayHetHan,
            String ngayVaoLam, String trangThai, String ghiChu, String maNV) {
        NhanVienCuaHangDAO.Sua(maCuaHang, maBoPhan, hoTen, ngaySinh, gioiTinh, CMND, ngayCap, noiCap,
                diaChi, sdt, email, chucVu, loaiHD, ngayKy, ngayHetHan, ngayVaoLam, trangThai, ghiChu, maNV);
    }
}

