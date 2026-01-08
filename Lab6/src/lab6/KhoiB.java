/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6;


public class KhoiB extends ThiSinh{
    private double toan;
    private double hoa;
    private double sinh;
    
    public KhoiB(String soBaoDanh, String hoTen, String diaChi, double uuTien,
                 double toan, double hoa, double sinh) {
        super(soBaoDanh, hoTen, diaChi, uuTien);
        this.toan = toan;
        this.hoa = hoa;
        this.sinh = sinh;
    }

    @Override
    public String toString() {
        return super.toString() + ", Khoi B [Toan: " + toan + ", Hoa: " + hoa + ", Sinh: " + sinh + "]";
    }
}
