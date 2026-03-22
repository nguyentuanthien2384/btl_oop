package BUS;

import DAO.BoPhanCuaHangDAO;
import javax.swing.JTextField;

public class BoPhanCuaHangBUS {

    public static void Moi(JTextField maBoPhan, JTextField tenBoPhan, JTextField ghiChu) {
        BoPhanCuaHangDAO.Moi(maBoPhan, tenBoPhan, ghiChu);
    }

    public static void Them(String maBoPhan, String tenBoPhan, String ghiChu) {
        BoPhanCuaHangDAO.Them(maBoPhan, tenBoPhan, ghiChu);
    }

    public static void Xoa(String maBoPhan) {
        BoPhanCuaHangDAO.Xoa(maBoPhan);
    }

    public static void Sua(String tenBoPhan, String ghiChu, String maBoPhan) {
        BoPhanCuaHangDAO.Sua(tenBoPhan, ghiChu, maBoPhan);
    }
}

