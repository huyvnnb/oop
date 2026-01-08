
package lab72;

import java.util.Scanner;


public class KhachTro {
    private int soNgayTro;
    private String loaiPhong;
    private double giaPhong;
    private Nguoi thongTinCaNhan;
    
    public KhachTro(){}

    public KhachTro(int soNgayTro, String loaiPhong, double giaPhong, Nguoi thongTinCaNhan) {
        this.soNgayTro = soNgayTro;
        this.loaiPhong = loaiPhong;
        this.giaPhong = giaPhong;
        this.thongTinCaNhan = thongTinCaNhan;
    }
    
    
    public void nhapThongTin(Scanner sc){
           
        System.out.print("So ngay tro: "); this.soNgayTro = Integer.parseInt(sc.nextLine());
        System.out.print("Loai phong: "); this.loaiPhong = sc.nextLine();
        System.out.print("Gia phong: "); this.giaPhong = Double.parseDouble(sc.nextLine());
        System.out.println("Thong tin ca nhan cua khach");
        Nguoi khach = new Nguoi(); khach.nhapThongTin(sc); this.thongTinCaNhan = khach;
    }
    
    public void hienThiThongTin(){
        System.out.println("So ngay tro: " + soNgayTro);
        System.out.println("Loai phong: " + loaiPhong);
        System.out.println("Gia phong: " + giaPhong);
        System.out.println("Thong tin ca nhan cua khach");
        this.thongTinCaNhan.hienThiThongTin();
        
    }
}
