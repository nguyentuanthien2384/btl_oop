package BUS;

import DAO.BangLuongCuaHangDAO;

public class BangLuongCuaHangBUS {

    public static void Them(String maLuong, String chucVu, String luongCoBan, String phuCap, String heSoLuong, String ngayNhap, String ghiChu) {
        BangLuongCuaHangDAO.Them(maLuong, chucVu, luongCoBan, phuCap, heSoLuong, ngayNhap, ghiChu);
    }

    public static void Xoa(String maLuong) {
        BangLuongCuaHangDAO.Xoa(maLuong);
    }

    public static void Sua(String chucVu, String luongCoBan, String phuCap, String heSoLuong, String ngayNhap, String ghiChu, String maLuong) {
        BangLuongCuaHangDAO.Sua(chucVu, luongCoBan, phuCap, heSoLuong, ngayNhap, ghiChu, maLuong);
    }

    public static String[] getThongTinLuongByMaLuong(String maLuong) {
        return BangLuongCuaHangDAO.getThongTinLuongByMaLuong(maLuong);
    }
}

