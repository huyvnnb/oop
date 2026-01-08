/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package de12;

/**
 *
 * @author ASUS
 */
public class NhanVienThuNgan extends NhanVien {
    private boolean isBietNgoaiNgu;

    public NhanVienThuNgan(boolean isBietNgoaiNgu, String hoTen, int thamNien, String queQuan, int soGioLamViec) {
        super(hoTen, thamNien, queQuan, soGioLamViec);
        this.isBietNgoaiNgu = isBietNgoaiNgu;
    }

    @Override
    public long tinhLuong() {
        return this.soGioLamViec * this.LUONG_GIO;
    }

    public boolean isIsBietNgoaiNgu() {
        return isBietNgoaiNgu;
    }
    
    
    
}
