
package de211;

public class MayTinhBang extends HangHoa {
    private double kichThuocManHinh;

    public MayTinhBang(double kichThuocManHinh, String maHang, String tenHang, long giaNhap, long giaBan) {
        super(tenHang, maHang, giaNhap, giaBan);
        this.kichThuocManHinh = kichThuocManHinh;
    }

    @Override
    public double tinhLoiNhuan() {
        return (giaBan - giaNhap) * (1 - THUONG_BAN_HANG);
    }

    public double getKichThuocManHinh() {
        return kichThuocManHinh;
    }

    public void setKichThuocManHinh(double kichThuocManHinh) {
        this.kichThuocManHinh = kichThuocManHinh;
    }
    
    
}
