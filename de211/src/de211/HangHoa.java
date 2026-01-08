package de211;

public abstract class HangHoa {
    public static double THUONG_BAN_HANG = 0.2;
    protected String tenHang;
    protected String maHang;
    protected long giaNhap;
    protected long giaBan;

    public HangHoa(String maHang, String tenHang, long giaNhap, long giaBan) {
        this.tenHang = tenHang;
        this.maHang = maHang;
        this.giaNhap = giaNhap;
        this.giaBan = giaBan;
    }
    
    public abstract double tinhLoiNhuan();

    public String getTenHang() {
        return tenHang;
    }

    public void setTenHang(String tenHang) {
        this.tenHang = tenHang;
    }

    public String getMaHang() {
        return maHang;
    }

    public void setMaHang(String maHang) {
        this.maHang = maHang;
    }

    public long getGiaNhap() {
        return giaNhap;
    }

    public void setGiaNhap(long giaNhap) {
        this.giaNhap = giaNhap;
    }

    public long getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(long giaBan) {
        this.giaBan = giaBan;
    }
    
    
}
