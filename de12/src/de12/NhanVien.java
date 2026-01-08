
package de12;

public abstract class NhanVien {
    protected final long LUONG_GIO = 100000L;
    protected String hoTen;
    protected int thamNien;
    protected String queQuan;
    protected int soGioLamViec;
    
    public NhanVien(){}

    public NhanVien(String hoTen, int thamNien, String queQuan, int soGioLamViec) {
        this.hoTen = hoTen;
        this.thamNien = thamNien;
        this.queQuan = queQuan;
        this.soGioLamViec = soGioLamViec;
    }
    
    public abstract long tinhLuong();
    
    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getThamNien() {
        return thamNien;
    }

    public void setThamNien(int thamNien) {
        this.thamNien = thamNien;
    }

    public String getQueQuan() {
        return queQuan;
    }

    public void setQueQuan(String queQuan) {
        this.queQuan = queQuan;
    }

    public int getSoGioLamViec() {
        return soGioLamViec;
    }

    public void setSoGioLamViec(int soGioLamViec) {
        this.soGioLamViec = soGioLamViec;
    }

    @Override
    public String toString() {
        return "NhanVien{" + "hoTen=" + hoTen + ", thamNien=" + thamNien + ", queQuan=" + queQuan + ", soGioLamViec=" + soGioLamViec + '}';
    }
    
    
}
