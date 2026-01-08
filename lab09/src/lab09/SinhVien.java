/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab09;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class SinhVien {
    protected String maSinhVien;
    protected String hoTen;
    protected String ngaySinh;
    protected String gioiTinh;
    protected float diemTB;
    
    public SinhVien(){}

    public SinhVien(String maSinhVien, String hoTen, String ngaySinh, String gioiTinh, float diemTB) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.diemTB = diemTB;
    }

    public void nhapThongTin(Scanner sc){
        System.out.print("Nhap ma sinh vien: ");
        String maSinhVien = sc.nextLine();
        System.out.print("Nhap ho ten: ");
        String hoTen = sc.nextLine();
        System.out.print("Nhap ngay sinh: ");
        String ngaySinh = sc.nextLine();
        System.out.print("Nhap gioi tinh: ");
        String gioiTinh = sc.nextLine();
        System.out.print("Nhap diem trung binh: ");
        float diemTB = Float.parseFloat(sc.nextLine());
        
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.diemTB = diemTB;
    }
    
    @Override
    public String toString() {
        return "SinhVien{" + "maSinhVien=" + maSinhVien + ", hoTen=" + hoTen + ", ngaySinh=" + ngaySinh + ", gioiTinh=" + gioiTinh + ", diemTB=" + diemTB + '}';
    }
    
    
}
