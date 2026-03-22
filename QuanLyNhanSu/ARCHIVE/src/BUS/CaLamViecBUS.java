package BUS;

import DAO.CaLamViecDAO;

public class CaLamViecBUS {

    public static void Them(String maCa, String tenCa, String gioBatDau, String gioKetThuc, String ghiChu) {
        CaLamViecDAO.Them(maCa, tenCa, gioBatDau, gioKetThuc, ghiChu);
    }

    public static void Xoa(String maCa) {
        CaLamViecDAO.Xoa(maCa);
    }

    public static void Sua(String tenCa, String gioBatDau, String gioKetThuc, String ghiChu, String maCa) {
        CaLamViecDAO.Sua(tenCa, gioBatDau, gioKetThuc, ghiChu, maCa);
    }
}

