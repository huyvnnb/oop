
package de21;

public class NhanVien extends CanBo {
    private String nganhDaoTao;

    public NhanVien(String nganhDaoTao, String hoTen, int namSinh, String gioiTinh, String diaChi, double heSoLuong) {
        super(hoTen, namSinh, gioiTinh, diaChi, heSoLuong);
        this.nganhDaoTao = nganhDaoTao;
    }

    @Override
    public double tinhLuong() {
        return this.heSoLuong * LUONG_CO_BAN;
    }
    
    @Override
    public String toString() {
        return "Nhanvien," + hoTen + "," + namSinh + "," + gioiTinh + "," + diaChi + "," + heSoLuong + "," + tinhLuong() + "," + nganhDaoTao;
    }
    
}
