package BUS;

import DAO.CuaHangDAO;

public class CuaHangBUS {

    public static void Them(String maCuaHang, String tenCuaHang, String diaChi, String sdt, String ghiChu) {
        CuaHangDAO.Them(maCuaHang, tenCuaHang, diaChi, sdt, ghiChu);
    }

    public static void Xoa(String maCuaHang) {
        CuaHangDAO.Xoa(maCuaHang);
    }

    public static void Sua(String tenCuaHang, String diaChi, String sdt, String ghiChu, String maCuaHang) {
        CuaHangDAO.Sua(tenCuaHang, diaChi, sdt, ghiChu, maCuaHang);
    }
}

