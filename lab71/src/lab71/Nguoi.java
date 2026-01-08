package lab71;

import java.util.Scanner;

public class Nguoi {
    private String hoTen;
    private int tuoi;
    private int namSinh;
    private String ngheNghiep;
    
    public Nguoi(){}

    public Nguoi(String hoTen, int tuoi, int namSinh, String ngheNghiep) {
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.namSinh = namSinh;
        this.ngheNghiep = ngheNghiep;
    }
    
    public void nhapThongTin(Scanner sc){
        System.out.print("Nhap ten: "); this.hoTen = sc.nextLine();
        System.out.print("Nhap tuoi: "); this.tuoi = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap nam sinh: "); this.namSinh = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap nghe nghiep: "); this.ngheNghiep = sc.nextLine();
    }
    
    public void hienThiThongTin() {
        System.out.println("Ho va Ten: " + hoTen);
        System.out.println("Tuoi: " + tuoi);
        System.out.println("Nam sinh: " + namSinh);
        System.out.println("Nghe nghiep: " +  ngheNghiep);
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public int getNamSinh() {
        return namSinh;
    }

    public void setNamSinh(int namSinh) {
        this.namSinh = namSinh;
    }

    public String getNgheNghiep() {
        return ngheNghiep;
    }

    public void setNgheNghiep(String ngheNghiep) {
        this.ngheNghiep = ngheNghiep;
    }
    
    
}
