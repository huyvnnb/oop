
package lab72;

import java.util.Scanner;

public class Nguoi {
    private String hoTen;
    private int tuoi;
    private int namSinh;
    private String soCMND;

    public Nguoi() {}

    public Nguoi(String hoTen, int tuoi, int namSinh, String soCMND) {
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.namSinh = namSinh;
        this.soCMND = soCMND;
    }

    public void nhapThongTin(Scanner sc) {
        System.out.print("Nhap ten: "); this.hoTen = sc.nextLine();
        System.out.print("Nhap tuoi: "); this.tuoi = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap nam sinh: "); this.namSinh = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap so CMND: "); this.soCMND = sc.nextLine();
    }

    public void hienThiThongTin() {
        System.out.println("Ho va Ten: " + hoTen);
        System.out.println("Tuoi: " + tuoi);
        System.out.println("Nam sinh: " + namSinh);
        System.out.println("So CMND: " +  soCMND);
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

    public String getSoCMND() {
        return soCMND;
    }

    public void setSoCMND(String soCMND) {
        this.soCMND = soCMND;
    }

    
    
}
