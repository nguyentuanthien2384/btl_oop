/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ENTITY;

import java.io.Serializable;

/**
 *
 * @author System
 */
public class LuongThangCuaHang implements Serializable {

    private String maNV, thang, nam, maLuong, luongCoBan, soNgayCong, soNgayNghi,
            soGioTangCa, tienTangCa, phuCap, hoaHong, khauTru, tongLuong, ghiChu;

    public LuongThangCuaHang(String maNV, String thang, String nam, String maLuong,
            String luongCoBan, String soNgayCong, String soNgayNghi, String soGioTangCa,
            String tienTangCa, String phuCap, String hoaHong, String khauTru,
            String tongLuong, String ghiChu) {
        this.maNV = maNV;
        this.thang = thang;
        this.nam = nam;
        this.maLuong = maLuong;
        this.luongCoBan = luongCoBan;
        this.soNgayCong = soNgayCong;
        this.soNgayNghi = soNgayNghi;
        this.soGioTangCa = soGioTangCa;
        this.tienTangCa = tienTangCa;
        this.phuCap = phuCap;
        this.hoaHong = hoaHong;
        this.khauTru = khauTru;
        this.tongLuong = tongLuong;
        this.ghiChu = ghiChu;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getThang() {
        return thang;
    }

    public void setThang(String thang) {
        this.thang = thang;
    }

    public String getNam() {
        return nam;
    }

    public void setNam(String nam) {
        this.nam = nam;
    }

    public String getMaLuong() {
        return maLuong;
    }

    public void setMaLuong(String maLuong) {
        this.maLuong = maLuong;
    }

    public String getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(String luongCoBan) {
        this.luongCoBan = luongCoBan;
    }

    public String getSoNgayCong() {
        return soNgayCong;
    }

    public void setSoNgayCong(String soNgayCong) {
        this.soNgayCong = soNgayCong;
    }

    public String getSoNgayNghi() {
        return soNgayNghi;
    }

    public void setSoNgayNghi(String soNgayNghi) {
        this.soNgayNghi = soNgayNghi;
    }

    public String getSoGioTangCa() {
        return soGioTangCa;
    }

    public void setSoGioTangCa(String soGioTangCa) {
        this.soGioTangCa = soGioTangCa;
    }

    public String getTienTangCa() {
        return tienTangCa;
    }

    public void setTienTangCa(String tienTangCa) {
        this.tienTangCa = tienTangCa;
    }

    public String getPhuCap() {
        return phuCap;
    }

    public void setPhuCap(String phuCap) {
        this.phuCap = phuCap;
    }

    public String getHoaHong() {
        return hoaHong;
    }

    public void setHoaHong(String hoaHong) {
        this.hoaHong = hoaHong;
    }

    public String getKhauTru() {
        return khauTru;
    }

    public void setKhauTru(String khauTru) {
        this.khauTru = khauTru;
    }

    public String getTongLuong() {
        return tongLuong;
    }

    public void setTongLuong(String tongLuong) {
        this.tongLuong = tongLuong;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

}

