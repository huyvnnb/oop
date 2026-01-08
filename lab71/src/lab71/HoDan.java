
package lab71;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HoDan {
    private int soThanhVien;
    private int soNha;
    private List<Nguoi> thanhVien;

    public HoDan(){
        this.soThanhVien = 0;
        this.thanhVien = new ArrayList<>();
    }
    
    public HoDan(int soThanhVien, int soNha, List<Nguoi> thanhVien) {
        this.soThanhVien = soThanhVien;
        this.soNha = soNha;
        this.thanhVien = thanhVien;
    }
    
    public void nhapThongTin(Scanner sc){
        System.out.println("\nNHAP THONG TIN HO DAN");
        System.out.print("So nha: "); this.soNha = Integer.parseInt(sc.nextLine());
        System.out.print("So thanh vien: "); this.soThanhVien = Integer.parseInt(sc.nextLine());
        for(int i=0; i<this.soThanhVien; i++){
            System.out.println("- Thong tin thanh vien thu " + (i + 1) + ":");
            Nguoi tv = new Nguoi();
            tv.nhapThongTin(sc);
            thanhVien.add(tv);
        }
    }
    
    public void hienThiThongTin(){
        System.out.println("THONG TIN HO DAN");
        System.out.println("So nha: " + soNha);
        System.out.println("So thanh vien: " + soThanhVien);
        System.out.println("Danh sach thanh vien");
        int i = 1;
        for(Nguoi tv : thanhVien){
            System.out.println("- Thanh vien thu " + (i++) + ":");
            tv.hienThiThongTin();
        }
    }

    public int getSoThanhVien() {
        return soThanhVien;
    }

    public void setSoThanhVien(int soThanhVien) {
        this.soThanhVien = soThanhVien;
    }

    public int getSoNha() {
        return soNha;
    }

    public void setSoNha(int soNha) {
        this.soNha = soNha;
    }

    public List<Nguoi> getThanhVien() {
        return thanhVien;
    }

    public void setThanhVien(List<Nguoi> thanhVien) {
        this.thanhVien = thanhVien;
    }
    
    
}
