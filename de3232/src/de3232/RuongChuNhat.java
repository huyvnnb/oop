/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package de3232;

/**
 *
 * @author ASUS
 */
public class RuongChuNhat extends Ruong {
    private long chieuDai;
    private long chieuRong;

    public RuongChuNhat(long chieuDai, long chieuRong, String maRuong, String tenChuHo, String loaiCayTrong) {
        super(maRuong, tenChuHo, loaiCayTrong);
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }

    
    @Override
    public long tinhDienTich() {
        return this.chieuDai * this.chieuRong;
    }
    
    public long getChieuDai() {
        return chieuDai;
    }

    public void setChieuDai(long chieuDai) {
        this.chieuDai = chieuDai;
    }

    public long getChieuRong() {
        return chieuRong;
    }

    public void setChieuRong(long chieuRong) {
        this.chieuRong = chieuRong;
    }

    @Override
    public String toString() {
        return "ChuNhat," + maRuong + "," + tenChuHo + "," + loaiCayTrong + "," + chieuDai + "," + chieuRong;
    }

    
    
    
}
