package de32;

public abstract class Ruong {
    protected static final int DIEN_TICH_MAX = 100;
    protected String maRuong;
    protected String tenChuHo;
    protected String loaiCayTrong;

    public Ruong(String maRuong, String tenChuHo, String loaiCayTrong) {
        this.maRuong = maRuong;
        this.tenChuHo = tenChuHo;
        this.loaiCayTrong = loaiCayTrong;
    }
    
    
    public abstract double dienTich();

    public String getMaRuong() {
        return maRuong;
    }

    public void setMaRuong(String maRuong) {
        this.maRuong = maRuong;
    }

    public String getTenChuHo() {
        return tenChuHo;
    }

    public void setTenChuHo(String tenChuHo) {
        this.tenChuHo = tenChuHo;
    }

    public String getLoaiCayTrong() {
        return loaiCayTrong;
    }

    public void setLoaiCayTrong(String loaiCayTrong) {
        this.loaiCayTrong = loaiCayTrong;
    }

    @Override
    public String toString() {
        return "Ruong{" + "maRuong=" + maRuong + ", tenChuHo=" + tenChuHo + ", loaiCayTrong=" + loaiCayTrong + '}';
    }
    
    
    
}
