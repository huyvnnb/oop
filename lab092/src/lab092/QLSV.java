
package lab092;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class QLSV {
    public static void ghiFile(String filename, List<SinhVien> list) throws Exception {
        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename));
        out.writeObject(list);       
        out.close();
    }
    
    public static List<SinhVien> docFile(String filename) throws Exception {
        ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename));
        List<SinhVien> list = (List<SinhVien>) in.readObject();
        
        return list;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        List<SinhVien> htttList = new ArrayList<>();
        List<SinhVien> kmaList = new ArrayList<>();
        SinhVienHTTT httt = new SinhVienHTTT();
        SinhVienKMA kma = new SinhVienKMA();
        while(running) {
            System.out.println("----- NHAP THONG TIN SINH VIEN ------");
            System.out.println("1. Sinh vien HTTT");
            System.out.println("2. Sinh vien KMA");
            System.out.println("0. Thoat");

            System.out.print("Nhap lua chon: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    httt.nhapThongTin(sc);
                    htttList.add(httt);
                    break;
                case 2:
                    kma.nhapThongTin(sc);
                    kmaList.add(kma);
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
            }
        }
        
        try {
            ghiFile("svhttt.obj", htttList);
            ghiFile("svkma.obj", kmaList);
            
            List<SinhVien> svhttt = docFile("svhttt.obj");
            List<SinhVien> svkma = docFile("svkma.obj");
            
            System.out.println("--- Sinh vien HTTT ---");
            for(SinhVien s : svhttt) {
                System.out.println((SinhVienHTTT) s);
            }
            
            System.out.println("--- Sinh vien KMA ---");
            for(SinhVien s : svkma) {
                System.out.println((SinhVienKMA) s);
            }
            
            
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        
        
        
        
    }
}
