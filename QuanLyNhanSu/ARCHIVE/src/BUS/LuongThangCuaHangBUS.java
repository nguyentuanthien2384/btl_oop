package BUS;

import DAO.LuongThangCuaHangDAO;
import javax.swing.JComboBox;

public class LuongThangCuaHangBUS {

    public static void getCBNhanVien(JComboBox nhanVien) {
        LuongThangCuaHangDAO.getCBNhanVien(nhanVien);
    }

    public static void getCBMaLuong(JComboBox maLuong) {
        LuongThangCuaHangDAO.getCBMaLuong(maLuong);
    }

    public static void Them(String maNV, String thang, String nam, String maLuong, String luongCoBan,
            String soNgayCong, String soNgayNghi, String soGioTangCa, String tienTangCa,
            String phuCap, String hoaHong, String khauTru, String tongLuong, String ghiChu) {
        LuongThangCuaHangDAO.Them(maNV, thang, nam, maLuong, luongCoBan, soNgayCong, soNgayNghi,
                soGioTangCa, tienTangCa, phuCap, hoaHong, khauTru, tongLuong, ghiChu);
    }

    public static void Xoa(String maNV, String thang, String nam) {
        LuongThangCuaHangDAO.Xoa(maNV, thang, nam);
    }

    public static void Sua(String maLuong, String luongCoBan, String soNgayCong, String soNgayNghi,
            String soGioTangCa, String tienTangCa, String phuCap, String hoaHong, String khauTru,
            String tongLuong, String ghiChu, String maNV, String thang, String nam) {
        LuongThangCuaHangDAO.Sua(maLuong, luongCoBan, soNgayCong, soNgayNghi, soGioTangCa,
                tienTangCa, phuCap, hoaHong, khauTru, tongLuong, ghiChu, maNV, thang, nam);
    }

    public static boolean kiemTraLuongThang(String maNV, String thang, String nam) {
        return LuongThangCuaHangDAO.kiemTraLuongThang(maNV, thang, nam);
    }

    public static int[] tinhChamCong(String maNV, String thang, String nam) {
        return LuongThangCuaHangDAO.tinhChamCong(maNV, thang, nam);
    }

    public static double tinhHoaHong(String maNV, String thang, String nam) {
        return LuongThangCuaHangDAO.tinhHoaHong(maNV, thang, nam);
    }

    public static String[] getThongTinLuong(String maNV) {
        return LuongThangCuaHangDAO.getThongTinLuong(maNV);
    }
}

