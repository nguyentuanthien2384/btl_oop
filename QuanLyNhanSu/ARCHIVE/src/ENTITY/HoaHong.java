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
public class HoaHong implements Serializable {

    private String maHoaHong, maNV, ngay, doanhThu, tyLeHoaHong, tienHoaHong, ghiChu;

    public HoaHong(String maHoaHong, String maNV, String ngay, String doanhThu,
            String tyLeHoaHong, String tienHoaHong, String ghiChu) {
        this.maHoaHong = maHoaHong;
        this.maNV = maNV;
        this.ngay = ngay;
        this.doanhThu = doanhThu;
        this.tyLeHoaHong = tyLeHoaHong;
        this.tienHoaHong = tienHoaHong;
        this.ghiChu = ghiChu;
    }

    public String getMaHoaHong() {
        return maHoaHong;
    }

    public void setMaHoaHong(String maHoaHong) {
        this.maHoaHong = maHoaHong;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getNgay() {
        return ngay;
    }

    public void setNgay(String ngay) {
        this.ngay = ngay;
    }

    public String getDoanhThu() {
        return doanhThu;
    }

    public void setDoanhThu(String doanhThu) {
        this.doanhThu = doanhThu;
    }

    public String getTyLeHoaHong() {
        return tyLeHoaHong;
    }

    public void setTyLeHoaHong(String tyLeHoaHong) {
        this.tyLeHoaHong = tyLeHoaHong;
    }

    public String getTienHoaHong() {
        return tienHoaHong;
    }

    public void setTienHoaHong(String tienHoaHong) {
        this.tienHoaHong = tienHoaHong;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

}

