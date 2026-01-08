package lab6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TuyenSinh {
    private List<ThiSinh> dsThiSinh;
    private Scanner sc;
    
    public TuyenSinh(){
        this.dsThiSinh = new ArrayList<>();
        this.sc = new Scanner(System.in);
    }
    
    public void nhapThiSinh() {
        System.out.println("Chon khoi thi (A/B/C): ");
        String khoi = sc.nextLine().trim().toUpperCase();

        System.out.print("So bao danh: ");
        String sbd = sc.nextLine();
        System.out.print("Ho ten: ");
        String hoTen = sc.nextLine();
        System.out.print("Dia chi: ");
        String diaChi = sc.nextLine();
        System.out.print("Uu tien: ");
        double uuTien = Double.parseDouble(sc.nextLine());

        switch (khoi) {
            case "A":
                System.out.print("Diem Toan: "); double toanA = Double.parseDouble(sc.nextLine());
                System.out.print("Diem Ly: "); double ly = Double.parseDouble(sc.nextLine());
                System.out.print("Diem Hoa: "); double hoa = Double.parseDouble(sc.nextLine());
                dsThiSinh.add(new KhoiA(sbd, hoTen, diaChi, uuTien, toanA, ly, hoa));
                break;
            case "B":
                System.out.print("Diem Toan: "); double toanB = Double.parseDouble(sc.nextLine());
                System.out.print("Diem Hoa: "); double hoaB = Double.parseDouble(sc.nextLine());
                System.out.print("Diem Sinh: "); double sinh = Double.parseDouble(sc.nextLine());
                dsThiSinh.add(new KhoiB(sbd, hoTen, diaChi, uuTien, toanB, hoaB, sinh));
                break;
            case "C":
                System.out.print("Diem Van: "); double van = Double.parseDouble(sc.nextLine());
                System.out.print("Diem Su: "); double su = Double.parseDouble(sc.nextLine());
                System.out.print("Diem Dia: "); double dia = Double.parseDouble(sc.nextLine());
                dsThiSinh.add(new KhoiC(sbd, hoTen, diaChi, uuTien, van, su, dia));
                break;
            default:
                System.out.println("Khoi khong hop le!");
        }
    }
    
    public void hienThi() {
        for (ThiSinh ts : dsThiSinh) {
            System.out.println(ts);
        }
    }

    public ThiSinh timThiSinh(String sbd) {
        for (ThiSinh ts : dsThiSinh) {
            if (ts.getSoBaoDanh().equals(sbd)) return ts;
        }
        return null;
    }
    
    public static void main(String[] args) {
        TuyenSinh ts = new TuyenSinh();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Nhap thi sinh");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Tim thi sinh theo so bao danh");
            System.out.println("4. Thoat");
            System.out.print("Chon: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch(choice) {
                case 1: ts.nhapThiSinh(); break;
                case 2: ts.hienThi(); break;
                case 3:
                    System.out.print("Nhap so bao danh: ");
                    String sbd = sc.nextLine();
                    ThiSinh tim = ts.timThiSinh(sbd);
                    if (tim != null) System.out.println(tim);
                    else System.out.println("Khong tim thay thi sinh!");
                    break;
                case 4: System.exit(0);
                default: System.out.println("Chuc nang khong hop le!");
            }
        }
    }

}
