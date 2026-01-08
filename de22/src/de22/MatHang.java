
package de22;

public abstract class MatHang {
    protected static final double TY_LE_GIA_VON = 0.4;
    protected String maHang;
    protected String tenMatHang;
    protected int soLuong;
    protected long giaVon;;

    public MatHang(String maHang, String tenMatHang, int soLuong, long giaVon) {
        this.maHang = maHang;
        this.tenMatHang = tenMatHang;
        this.soLuong = soLuong;
        this.giaVon = giaVon;
    }


    public abstract long giaTrenMenu();
    
    public String getTenMatHang() {
        return tenMatHang;
    }

    public void setTenMatHang(String tenMatHang) {
        this.tenMatHang = tenMatHang;
    }

    public String getMaHang() {
        return maHang;
    }

    public void setMaHang(String maHang) {
        this.maHang = maHang;
    }

    public long getGiaVon() {
        return giaVon;
    }

    public void setGiaVon(long giaVon) {
        this.giaVon = giaVon;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
    
    

    @Override
    public String toString() {
        return "MatHang{" + "tenMatHang=" + tenMatHang + ", maHang=" + maHang + ", giaVon=" + giaVon + '}';
    }
    
    
    
}
