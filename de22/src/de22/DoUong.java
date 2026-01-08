
package de22;

public class DoUong extends MatHang{
    private boolean coNongKhong;

    public DoUong(String maHang, String tenMatHang, int soLuong, long giaVon, boolean coNongKhong) {
        super(maHang, tenMatHang, soLuong, giaVon);
        this.coNongKhong = coNongKhong;
    }

    
    

    public boolean isCoNongKhong() {
        return coNongKhong;
    }

    public void setCoNongKhong(boolean coNongKhong) {
        this.coNongKhong = coNongKhong;
    }

    @Override
    public long giaTrenMenu() {
        return (long) (this.giaVon / TY_LE_GIA_VON);
    }

    @Override
    public String toString() {
        return "DoUong{" + "coNongKhong=" + coNongKhong + '}';
    }
    
    
    
}
