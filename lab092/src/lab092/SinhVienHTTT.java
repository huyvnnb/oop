
package lab092;

import java.util.Scanner;


public class SinhVienHTTT extends SinhVien {
    private Long hocPhi;
    
    public SinhVienHTTT(){}

    public SinhVienHTTT(Long hocPhi, String maSinhVien, String hoTen, String ngaySinh, String gioiTinh, float diemTB) {
        super(maSinhVien, hoTen, ngaySinh, gioiTinh, diemTB);
        this.hocPhi = hocPhi;
    }

    @Override
    public void nhapThongTin(Scanner sc){
        super.nhapThongTin(sc);
        System.out.print("Nhap hoc phi: ");
        this.hocPhi = Long.valueOf(sc.nextLine());
    }
    
    @Override
    public String toString() {
        return "SinhVienHTTT{" + "maSinhVien=" + maSinhVien + ", hoTen=" + hoTen + ", ngaySinh=" + ngaySinh + ", gioiTinh=" + gioiTinh + ", diemTB=" + diemTB + ", hocPhi=" + hocPhi + '}';
    }
   
}
