
package lab6;

public class KhoiC extends ThiSinh{
    private double van;
    private double su;
    private double dia;
    
    public KhoiC(String soBaoDanh, String hoTen, String diaChi, double uuTien,
                 double van, double su, double dia) {
        super(soBaoDanh, hoTen, diaChi, uuTien);
        this.van = van;
        this.su = su;
        this.dia = dia;
    }

    @Override
    public String toString() {
        return super.toString() + ", Khoi C [Van: " + van + ", Su: " + su + ", Dia: " + dia + "]";
    }
}
