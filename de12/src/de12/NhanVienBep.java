/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package de12;

/**
 *
 * @author ASUS
 */
public class NhanVienBep extends NhanVien{
    private boolean isBepTruong;
    private long thuongChucVu;

    public NhanVienBep(boolean isBepTruong, long thuongChucVu, String hoTen, int thamNien, String queQuan, int soGioLamViec) {
        super(hoTen, thamNien, queQuan, soGioLamViec);
        this.isBepTruong = isBepTruong;
        this.thuongChucVu = thuongChucVu;
    }
    
    @Override
    public long tinhLuong(){
        long luong = this.soGioLamViec * this.LUONG_GIO;
        if(this.isBepTruong){
            luong += thuongChucVu;
        }
        return luong;
    }

    public boolean isIsBepTruong() {
        return isBepTruong;
    }

    public void setIsBepTruong(boolean isBepTruong) {
        this.isBepTruong = isBepTruong;
    }

    public long getThuongChucVu() {
        return thuongChucVu;
    }

    public void setThuongChucVu(long thuongChucVu) {
        this.thuongChucVu = thuongChucVu;
    }
    
    
}
