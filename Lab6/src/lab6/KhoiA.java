/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6;

/**
 *
 * @author ASUS
 */
public class KhoiA extends ThiSinh{
    private double toan;
    private double ly;
    private double hoa;

    public KhoiA(String soBaoDanh, String hoTen, String diaChi, double uuTien,
                 double toan, double ly, double hoa) {
        super(soBaoDanh, hoTen, diaChi, uuTien);
        this.toan = toan;
        this.ly = ly;
        this.hoa = hoa;
    }

    @Override
    public String toString() {
        return super.toString() + ", Khoi A [Toan: " + toan + ", Ly: " + ly + ", Hoa: " + hoa + "]";
    }
}
