
package de32;

public class RuongVuong extends Ruong{
    private double doDaiCanh;

    public RuongVuong(String maRuong, String tenChuHo, String loaiCayTrong, double doDaiCanh) {
        super(maRuong, tenChuHo, loaiCayTrong);
        this.doDaiCanh = doDaiCanh;
    }
    

    @Override
    public double dienTich() {
        return this.doDaiCanh * this.doDaiCanh;
    }

    public double getDoDaiCanh() {
        return doDaiCanh;
    }

    public void setDoDaiCanh(double doDaiCanh) {
        this.doDaiCanh = doDaiCanh;
    }
    
    
}
