package lab092;

public class NhanVien extends Person{
    private String phongBan;
    private double heSoLuong;
    private int thamNien;
    private Long luongCoBan;

    public NhanVien(String phongBan, double heSoLuong, int thamNien, Long luongCoBan, String hoTen, String ngaySinh, String diaChi, String gioiTinh) {
        super(hoTen, ngaySinh, diaChi, gioiTinh);
        this.phongBan = phongBan;
        this.heSoLuong = heSoLuong;
        this.thamNien = thamNien;
        this.luongCoBan = luongCoBan;
    }

    public double luongThucLinh(){
        return this.luongCoBan * this.heSoLuong * (1.0 + this.thamNien / 100);
    }
    
    @Override
    public String toString() {
        return hoTen + "," + ngaySinh + "," + diaChi + "," + gioiTinh + ","
             + phongBan + "," + heSoLuong + "," + thamNien + "," + luongCoBan;
    }

    public String getPhongBan() {
        return phongBan;
    }

    public double getHeSoLuong() {
        return heSoLuong;
    }

    public int getThamNien() {
        return thamNien;
    }

    public Long getLuongCoBan() {
        return luongCoBan;
    }
    
    
}

