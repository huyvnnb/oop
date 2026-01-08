/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai3;

/**
 *
 * @author ASUS
 */
public class SanPhamXachTay extends SanPham{
    private String nguonGoc;
    private String tinhTrang;

    public SanPhamXachTay(String nguonGoc, String tinhTrang, String maSanPham, String tenSanPham, long giaBan) {
        super(maSanPham, tenSanPham, giaBan);
        this.nguonGoc = nguonGoc;
        this.tinhTrang = tinhTrang;
    }

    public String getNguonGoc() {
        return nguonGoc;
    }

    public void setNguonGoc(String nguonGoc) {
        this.nguonGoc = nguonGoc;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public void inThongTin() {
        System.out.printf("Ma san pham: %s | Ten san pham: %s | Gia ban: %d | Nguon goc: %s | Tinh trang: %s\n", maSanPham, tenSanPham, giaBan, nguonGoc, tinhTrang);
    }
    
    @Override
    public String toString() {
        return "CH," + maSanPham + "," + tenSanPham + "," + giaBan + "," + nguonGoc + "," + tinhTrang;
    }
    
}
