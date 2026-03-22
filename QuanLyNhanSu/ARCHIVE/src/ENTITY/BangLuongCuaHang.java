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
public class BangLuongCuaHang implements Serializable {

    private String maLuong, chucVu, luongCoBan, phuCap, heSoLuong, ngayNhap, ghiChu;

    public BangLuongCuaHang(String maLuong, String chucVu, String luongCoBan, String phuCap,
            String heSoLuong, String ngayNhap, String ghiChu) {
        this.maLuong = maLuong;
        this.chucVu = chucVu;
        this.luongCoBan = luongCoBan;
        this.phuCap = phuCap;
        this.heSoLuong = heSoLuong;
        this.ngayNhap = ngayNhap;
        this.ghiChu = ghiChu;
    }

    public String getMaLuong() {
        return maLuong;
    }

    public void setMaLuong(String maLuong) {
        this.maLuong = maLuong;
    }

    public String getChucVu() {
        return chucVu;
    }

    public void setChucVu(String chucVu) {
        this.chucVu = chucVu;
    }

    public String getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(String luongCoBan) {
        this.luongCoBan = luongCoBan;
    }

    public String getPhuCap() {
        return phuCap;
    }

    public void setPhuCap(String phuCap) {
        this.phuCap = phuCap;
    }

    public String getHeSoLuong() {
        return heSoLuong;
    }

    public void setHeSoLuong(String heSoLuong) {
        this.heSoLuong = heSoLuong;
    }

    public String getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

}

