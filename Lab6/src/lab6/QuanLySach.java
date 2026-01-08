
package lab6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuanLySach {
    private List<TaiLieu> taiLieu;

    public QuanLySach() {
        this.taiLieu = new ArrayList<>();
    }
    
    public void thongTinTaiLieu(){
        for (TaiLieu tl : taiLieu){
            System.out.println(tl);
        }
    }
    
    public void nhapThongTinTaiLieu(){
        System.out.println("====== Nhap Tai Lieu =======");
        System.out.println("Vui long chon the loai: ");
        System.out.println("1. Sach");
        System.out.println("2. TapChi");
        System.out.println("3. Bao");
        
        int choice; System.out.println("Nhap lua chon: ");
        Scanner sc = new Scanner(System.in); choice = sc.nextInt(); sc.nextLine();
        TaiLieu tl = null;
        System.out.println("=====Thong tin=====");
        System.out.print("Nhap ma tai lieu: ");
        String ma = sc.nextLine();
        System.out.print("Nhap nha xuat ban: ");
        String nxb = sc.nextLine();
        System.out.print("Nhap so ban phat hanh: ");
        int soBan = Integer.parseInt(sc.nextLine());
        
        switch (choice) {
            case 1:
                System.out.print("Nhap ten tac gia: ");
                String tacGia = sc.nextLine();
                System.out.print("Nhap so trang: ");
                int soTrang = Integer.parseInt(sc.nextLine());
                tl = new Sach(ma, nxb, soBan, tacGia, soTrang);
                break;
            case 2:
                System.out.print("Nhap so phat hanh: ");
                int soPhatHanh = Integer.parseInt(sc.nextLine());
                System.out.print("Nhap thang phat hanh: ");
                int thangPhatHanh = Integer.parseInt(sc.nextLine());
                tl = new TapChi(ma, nxb, soBan, soPhatHanh, thangPhatHanh);
                break;
            case 3:
                System.out.print("Nhap ngay phat hanh: ");
                int ngayPhatHanh = Integer.parseInt(sc.nextLine());
                tl = new Bao(ma, nxb, soBan, ngayPhatHanh);
                break;
            default:
                System.out.println("Lua chon khong hop le");
                break;
        }
        
        if(tl != null){
            System.out.println("Da them tai lieu thanh cong");
            taiLieu.add(tl);
        }
    }
    
    public void hienThiTaiLieu(){
        for(TaiLieu tl : taiLieu){
            System.out.println(tl);
        }
    }
    
    public void hienThiTaiLieuTheoTheLoai(String type){
        type = type.trim();
        for(TaiLieu tl : taiLieu){
            switch (type) {
                case "Sach":
                    if (tl instanceof Sach) System.out.println(tl);
                    break;
                case "TapChi":
                    if (tl instanceof TapChi) System.out.println(tl);
                    break;
                case "Bao":
                    if (tl instanceof Bao) System.out.println(tl);
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
                    break;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuanLySach qltl = new QuanLySach();
        while (true) {
            System.out.println("\n--- Quan ly tai lieu ---");
            System.out.println("1. Nhap tai lieu");
            System.out.println("2. Hien thi danh sach tai lieu");
            System.out.println("3. Tim kiem theo loai");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            int choice = Integer.parseInt(sc.nextLine());
            
            switch (choice) {
                case 1:
                    qltl.nhapThongTinTaiLieu();
                    break;
                case 2:
                    qltl.hienThiTaiLieu();
                    break;
                case 3:
                    System.out.print("Nhap the loai can tim (Sach/TapChi/Bao): ");
                    String type = sc.nextLine().trim();
                    qltl.hienThiTaiLieuTheoTheLoai(type);
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
                    break;
            }
        }
    }
}
