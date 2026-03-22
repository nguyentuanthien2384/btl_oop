package BUS;

import DAO.HoaHongDAO;
import javax.swing.JComboBox;

public class HoaHongBUS {

    public static void getCBNhanVien(JComboBox nhanVien) {
        HoaHongDAO.getCBNhanVien(nhanVien);
    }

    public static void Them(String maHoaHong, String maNV, String ngay, String doanhThu,
            String tyLeHoaHong, String tienHoaHong, String ghiChu) {
        HoaHongDAO.Them(maHoaHong, maNV, ngay, doanhThu, tyLeHoaHong, tienHoaHong, ghiChu);
    }

    public static void Xoa(String maHoaHong) {
        HoaHongDAO.Xoa(maHoaHong);
    }

    public static void Sua(String maNV, String ngay, String doanhThu, String tyLeHoaHong,
            String tienHoaHong, String ghiChu, String maHoaHong) {
        HoaHongDAO.Sua(maNV, ngay, doanhThu, tyLeHoaHong, tienHoaHong, ghiChu, maHoaHong);
    }
}

