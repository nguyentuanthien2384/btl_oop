package BUS;

import DAO.ChamCongCuaHangDAO;
import javax.swing.JComboBox;

public class ChamCongCuaHangBUS {

    public static void getCBNhanVien(JComboBox nhanVien) {
        ChamCongCuaHangDAO.getCBNhanVien(nhanVien);
    }

    public static void getCBCaLamViec(JComboBox caLamViec) {
        ChamCongCuaHangDAO.getCBCaLamViec(caLamViec);
    }

    public static void Them(String maNV, String ngay, String maCa, String gioVao, String gioRa,
            String soGioLam, String trangThai, String ghiChu) {
        ChamCongCuaHangDAO.Them(maNV, ngay, maCa, gioVao, gioRa, soGioLam, trangThai, ghiChu);
    }

    public static void Xoa(String maNV, String ngay) {
        ChamCongCuaHangDAO.Xoa(maNV, ngay);
    }

    public static void Sua(String maCa, String gioVao, String gioRa, String soGioLam,
            String trangThai, String ghiChu, String maNV, String ngay) {
        ChamCongCuaHangDAO.Sua(maCa, gioVao, gioRa, soGioLam, trangThai, ghiChu, maNV, ngay);
    }

    public static boolean kiemTraChamCong(String maNV, String ngay) {
        return ChamCongCuaHangDAO.kiemTraChamCong(maNV, ngay);
    }
}

