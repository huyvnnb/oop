
package lab09;

import java.util.List;
import java.util.Scanner;


public class Lab09 {

    public static void main(String[] args) {
        String filename = "nhanvien.txt";
        List<NhanVien> ds = QLNV.docFile("nhanvien.dat");
        QLNV.ghiFile(ds, filename);
        QLNV.hienThiDS(ds);
        
        System.out.print("Nhap ten file copy: ");
        Scanner sc = new Scanner(System.in);
        String destFile = sc.nextLine();
        
        QLNV.copyFile(filename, destFile);
        
    }
    
}
