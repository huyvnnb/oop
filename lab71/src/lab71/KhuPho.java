
package lab71;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class KhuPho {
    
    private int soHoDan;
    private List<HoDan> danhSachHoDan;
    
    public KhuPho(){
        this.soHoDan = 0;
        this.danhSachHoDan = new ArrayList<>();
    }

    public KhuPho(int soHoDan) {
        this.soHoDan = soHoDan;
        this.danhSachHoDan = new ArrayList<>();
    }    
    
    
    public void nhapThongTin(Scanner sc){
        if(this.danhSachHoDan != null){
            this.danhSachHoDan.clear();
        }
        System.out.println("\nNHAP THONG TIN KHU PHO");
        System.out.print("So ho dan: "); this.soHoDan = Integer.parseInt(sc.nextLine());
        for(int i=0; i<this.soHoDan; i++){
            System.out.println("HO DAN " + (i+1) + ":");
            HoDan hd = new HoDan(); hd.nhapThongTin(sc);
            this.danhSachHoDan.add(hd);
        }
    }
    
    public void hienThiThongTin(){
        System.out.println("\nTHONG TIN KHU PHO");
        for(HoDan hd : danhSachHoDan){
            hd.hienThiThongTin();
        }
    }
    
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        KhuPho kp = new KhuPho();
        
        while(true){
            System.out.println("\n------------QUAN LY KHU PHO------------");
            System.out.println("1. Nhap thong tin khu pho");
            System.out.println("2. Hien thi thong tin khu pho");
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
                    System.exit(0);
                default:
                    System.out.println("Lua chon khong hop le");
            }
        }
    }
    
}
