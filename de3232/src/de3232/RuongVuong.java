/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package de3232;

/**
 *
 * @author ASUS
 */
public class RuongVuong extends Ruong {
    private long doDaiCanh;

    public RuongVuong(long doDaiCanh, String maRuong, String tenChuHo, String loaiCayTrong) {
        super(maRuong, tenChuHo, loaiCayTrong);
        this.doDaiCanh = doDaiCanh;
    }

    @Override
    public long tinhDienTich() {
        return this.doDaiCanh * this.doDaiCanh;
    }

    public long getDoDaiCanh() {
        return doDaiCanh;
    }

    public void setDoDaiCanh(long doDaiCanh) {
        this.doDaiCanh = doDaiCanh;
    }
    
    @Override
    public String toString() {
        return "Vuong," + maRuong + "," + tenChuHo + "," + loaiCayTrong + "," + doDaiCanh;
    }
    
}
