/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai3;

/**
 *
 * @author ASUS
 */
public class SanPhamChinhHang extends SanPham {
    private String nhaSanXuat;
    private int baoHanh;

    public SanPhamChinhHang(String nhaSanXuat, int baoHanh, String maSanPham, String tenSanPham, long giaBan) {
        super(maSanPham, tenSanPham, giaBan);
        this.nhaSanXuat = nhaSanXuat;
        this.baoHanh = baoHanh;
    }

    
    public String getNhaSanXuat() {
        return nhaSanXuat;
    }

    public void setNhaSanXuat(String nhaSanXuat) {
        this.nhaSanXuat = nhaSanXuat;
    }

    public int getBaoHanh() {
        return baoHanh;
    }

    public void setBaoHanh(int baoHanh) {
        this.baoHanh = baoHanh;
    }

    @Override
    public void inThongTin() {
        System.out.printf("Ma san pham: %s | Ten san pham: %s | Gia ban: %d | Nha san xuat: %s | Bao hanh: %d\n", maSanPham, tenSanPham, giaBan, nhaSanXuat, baoHanh);
    }
    
    @Override
    public String toString() {
        return "CH," + maSanPham + "," + tenSanPham + "," + giaBan + "," + nhaSanXuat + "," + baoHanh;
    }
}
