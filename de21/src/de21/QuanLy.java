package de21;


public class QuanLy extends CanBo {
    private double heSoChucVu;

    public QuanLy(double heSoChucVu, String hoTen, int namSinh, String gioiTinh, String diaChi, double heSoLuong) {
        super(hoTen, namSinh, gioiTinh, diaChi, heSoLuong);
        this.heSoChucVu = heSoChucVu;
    }

    @Override
    public double tinhLuong() {
        return heSoLuong * LUONG_CO_BAN * (1 + heSoChucVu);
    }
    
    @Override
    public String toString() {
        return "QuanLy," + hoTen + "," + namSinh + "," + gioiTinh + "," + diaChi + "," + heSoLuong + "," + tinhLuong() + "," + heSoChucVu;
    }
    
}
