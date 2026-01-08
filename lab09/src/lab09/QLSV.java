package lab09;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class QLSV {
    public static void main(String[] args) {
        String htttFile = "svhttt.dat";
        String kmaFile = "svkma.dat";
        Scanner sc = new Scanner(System.in);
        
        try (
            PrintWriter htttout = new PrintWriter(new FileWriter(htttFile, true));
            PrintWriter kmaout = new PrintWriter(new FileWriter(kmaFile, true))
        ) {
            SinhVienKMA kma = new SinhVienKMA();
            SinhVienHTTT httt = new SinhVienHTTT();
            boolean running = true;
            while(running) {
                System.out.println("----- NHAP THONG TIN SINH VIEN ------");
                System.out.println("1. Sinh vien HTTT");
                System.out.println("2. Sinh vien KMA");
                System.out.println("0. Thoat chuong trinh");

                System.out.print("Nhap lua chon: ");
                int choice = Integer.parseInt(sc.nextLine());
                
                switch (choice) {
                    case 1:
                        httt.nhapThongTin(sc);
                        htttout.println(httt.toString());
                        break;
                    case 2:
                        kma.nhapThongTin(sc);
                        kmaout.println(kma.toString());
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Lua chon khong hop le");
                }
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }
        
    }
}
