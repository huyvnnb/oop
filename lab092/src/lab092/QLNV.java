package lab092;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QLNV {
    public static List<NhanVien> nhapThongTin() throws Exception {
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        List<NhanVien> list = new ArrayList<>();
        while(running){
            System.out.print("Ho ten: "); String hoTen = sc.nextLine();
            System.out.print("Ngay sinh: "); String ngaySinh = sc.nextLine();
            System.out.print("Dia chi: "); String diaChi = sc.nextLine();
            System.out.print("Gioi tinh: "); String gioiTinh = sc.nextLine();
            System.out.println("Phong ban: "); String phongBan = sc.nextLine();
            System.out.print("He so luong: ");
            double heSoLuong = Double.parseDouble(sc.nextLine());
            System.out.print("Tham nien: ");
            int thamNien = Integer.parseInt(sc.nextLine());
            System.out.print("Luong co ban: ");
            Long luongCoBan = Long.valueOf(sc.nextLine());

            NhanVien nv = new NhanVien(phongBan, heSoLuong, thamNien, luongCoBan, hoTen, ngaySinh, diaChi, gioiTinh);
            list.add(nv);
            
            System.out.print("Nhap tiep khong (1: co, 0: khong): ");
            int choice = Integer.parseInt(sc.nextLine());
            if(choice == 0){
                running = false;
            }
        }   
        return list;
    }
    
    public static List<NhanVien> docFile(String fileName) throws Exception {
        List<NhanVien> list;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            list = (ArrayList<NhanVien>) in.readObject();
        }
        return list;
    }
    
    public static void hienThiDS(List<NhanVien> danhSachNV){
        System.out.println("--------------- DANH SACH NHAN VIEN ---------------");
        System.out.printf("%-20s %-12s %-10s %-25s %-20s %-15s %-20s %-20s\n",
                "HoTen", "NgaySinh", "GioiTinh", "DiaChi", "PhongBan", "HeSoLuong", "ThamNien", "LuongCoBan");
        for(NhanVien nv : danhSachNV){
            System.out.printf("%-20s %-12s %-10s %-25s %-20s %-15s %-20s %-20s\n",
                    nv.getHoTen(), nv.getNgaySinh(), nv.getGioiTinh(), nv.getDiaChi(), nv.getPhongBan(), nv.getHeSoLuong(), nv.getThamNien(), nv.getLuongCoBan());
        }
        System.out.println("---------------------------------------------------");
        
    }
    
    public static void ghiFile(List<NhanVien> danhSachNV, String fileName) {
        try (ObjectOutputStream w = new ObjectOutputStream(new FileOutputStream(fileName))) {
            w.writeObject(danhSachNV);
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
    
    public static void copyFile(String srcFile, String destFile){
        try (
            InputStream in = new FileInputStream(srcFile);
            OutputStream out = new FileOutputStream(destFile)
        ) {
            byte[] buffer = new byte[8192];
            int bytesRead;
            while((bytesRead = in.read(buffer)) != -1){
                out.write(buffer, 0, bytesRead);
            }
            
        } catch (IOException e){
            e.printStackTrace();
        }    
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            List<NhanVien> list = nhapThongTin();
            ghiFile(list, "nhanvien.dat");
            List<NhanVien> dsNhanVien = docFile("nhanvien.dat");
            hienThiDS(dsNhanVien);
            ghiFile(dsNhanVien, "nhanvien.obj");
            
            System.out.println("COPY FILE, nhap ten: ");
            String newFile = sc.nextLine();
            copyFile("nhanvien.obj", newFile);
            
        }
        catch (Exception e){
            e.printStackTrace();
        }
        
    }
}
