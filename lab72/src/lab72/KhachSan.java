
package lab72;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class KhachSan {
    private int soKhachTro;
    private List<KhachTro> danhSachKhachTro;
    
    public KhachSan(){
        this.soKhachTro = 0;
        danhSachKhachTro = new ArrayList<>();
    }
    
    public KhachSan(int soKhachTro){
        this.soKhachTro = soKhachTro;
        danhSachKhachTro = new ArrayList<>();
    }
    
    
    public void nhapThongTin(Scanner sc){
        if(this.danhSachKhachTro != null){
            danhSachKhachTro.clear();
        }
        System.out.println("\nNHAP THONG TIN KHACH TRO");
        System.out.print("So khach tro: "); this.soKhachTro = Integer.parseInt(sc.nextLine());
        for(int i=0; i<this.soKhachTro; i++){
            System.out.println("KHACH TRO " + (i+1) + ":");
            KhachTro kt = new KhachTro(); kt.nhapThongTin(sc);
            danhSachKhachTro.add(kt);
        }
    }
    
    public void hienThiThongTin(){
        System.out.println("\nTHONG TIN KHACH TRO");
        int i = 1;
        for(KhachTro kt : danhSachKhachTro){
            System.out.println("THONG TIN KHACH TRO " + (i++));
            kt.hienThiThongTin();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        KhachSan kp = new KhachSan();
        
        while(true){
            System.out.println("\n------------QUAN LY KHACH SAN------------");
            System.out.println("1. Nhap thong tin khach san");
            System.out.println("2. Hien thi thong tin khach san");
            System.out.println("0. Thoat chuong trinh");
            System.out.println("-----------------------------------------");
            
            System.out.print("Nhap lua chon: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    kp.nhapThongTin(sc);
                    break;
                case 2:
                    kp.hienThiThongTin();
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Lua chon khong hop le");
            }
        }
    }
    
}
