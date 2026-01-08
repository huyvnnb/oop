package lab09;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;


public class QLNV {    
    public static List<NhanVien> docFile(String fileName) {
        List<NhanVien> danhSachNV = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))){
            String line;
            while((line = br.readLine()) != null) {
                String[] data = line.split("\\$");
                if (data.length == 8) {
                    String hoTen = data[0];
                    String ngaySinh = data[1];
                    String diaChi = data[2];
                    String gioiTinh = data[3];
                    String phongBan = data[4];
                    double heSoLuong = Double.parseDouble(data[5]);
                    int thamNien = Integer.parseInt(data[6]);
                    Long luongCoBan = Long.valueOf(data[7]);
                    
                    NhanVien nv = new NhanVien(phongBan, heSoLuong, thamNien, luongCoBan, hoTen, ngaySinh, diaChi, gioiTinh);
                    danhSachNV.add(nv);
                }
            }
        } 
        catch (FileNotFoundException e){
            System.err.println("Khong tim thay file: " + fileName);
        }
        catch (IOException e){
            e.printStackTrace();
        }
        return danhSachNV;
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
        try (PrintWriter w = new PrintWriter(new FileWriter(fileName))) {
            w.println("--------------- DANH SACH NHAN VIEN ---------------");
            w.printf("%-20s %-12s %-10s %-25s %-20s %-15s %-20s %-20s\n",
                    "HoTen", "NgaySinh", "GioiTinh", "DiaChi", "PhongBan", "HeSoLuong", "ThamNien", "LuongCoBan");
            for(NhanVien nv : danhSachNV){
                w.printf("%-20s %-12s %-10s %-25s %-20s %-15s %-20s %-20s\n",
                        nv.getHoTen(), nv.getNgaySinh(), nv.getGioiTinh(), nv.getDiaChi(), nv.getPhongBan(), nv.getHeSoLuong(), nv.getThamNien(), nv.getLuongCoBan());
            }
            w.println("---------------------------------------------------");
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
    
    public static void copyFile(String srcFile, String destFile){
        try (
                BufferedReader br = new BufferedReader(new FileReader(srcFile));
                PrintWriter out = new PrintWriter(new FileWriter(destFile))
        ) {
            String line;
            while((line = br.readLine()) != null){
                out.println(line);
            }
        } catch (IOException e){
            
        }    
    }
}
