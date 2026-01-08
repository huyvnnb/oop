/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package de211;

/**
 *
 * @author ASUS
 */
public class DienThoai extends HangHoa {
    private long giaSimGhep;

    public DienThoai(long giaSimGhep, String maHang, String tenHang, long giaNhap, long giaBan) {
        super(tenHang, maHang, giaNhap, giaBan);
        this.giaSimGhep = giaSimGhep;
    }

    
    public long getGiaSimGhep() {
        return giaSimGhep;
    }

    public void setGiaSimGhep(long giaSimGhep) {
        this.giaSimGhep = giaSimGhep;
    }  

    @Override
    public double tinhLoiNhuan() {
        return (giaBan - giaNhap) * (1- THUONG_BAN_HANG) - giaSimGhep;
    }
}
