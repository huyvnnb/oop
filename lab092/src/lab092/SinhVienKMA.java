
package lab092;

import java.util.Scanner;

public class SinhVienKMA extends SinhVien {
    private String donVi;
    private Long luong;
    
    public SinhVienKMA(){}

    public SinhVienKMA(String donVi, Long luong, String maSinhVien, String hoTen, String ngaySinh, String gioiTinh, float diemTB) {
        super(maSinhVien, hoTen, ngaySinh, gioiTinh, diemTB);
        this.donVi = donVi;
        this.luong = luong;
    }
    
    @Override
    public void nhapThongTin(Scanner sc){
        super.nhapThongTin(sc);
        System.out.print("Nhap don vi: ");
        this.donVi = sc.nextLine();
        System.out.print("Nhap luong: ");
        this.luong = Long.valueOf(sc.nextLine());
    }

    @Override
    public String toString() {
        return "SinhVienKMA{" + "maSinhVien=" + maSinhVien + ", hoTen=" + hoTen + ", ngaySinh=" + ngaySinh + ", gioiTinh=" + gioiTinh + ", diemTB=" + diemTB + ", donVi=" + donVi + ", luong=" + luong + '}';
    }
    
    
}
