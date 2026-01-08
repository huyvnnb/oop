/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package de32;

/**
 *
 * @author ASUS
 */
public class RuongChuNhat extends Ruong{
    private double chieuDai;
    private double chieuRong;

    public RuongChuNhat(String maRuong, String tenChuHo, String loaiCayTrong, double chieuDai, double chieuRong) {
        super(maRuong, tenChuHo, loaiCayTrong);
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }
    
    @Override
    public double dienTich() {
        return this.chieuDai * this.chieuRong;
    }

    public double getChieuDai() {
        return chieuDai;
    }

    public void setChieuDai(double chieuDai) {
        this.chieuDai = chieuDai;
    }

    public double getChieuRong() {
        return chieuRong;
    }

    public void setChieuRong(double chieuRong) {
        this.chieuRong = chieuRong;
    }

    
    
}
