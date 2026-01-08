
package de22;


public class MonAn extends MatHang{
    private boolean canTrinhDien;

    public MonAn(String maHang, String tenMatHang, int soLuong, long giaVon, boolean canTrinhDien) {
        super(maHang, tenMatHang, soLuong, giaVon);
        this.canTrinhDien = canTrinhDien;
    }

    
    

    @Override
    public long giaTrenMenu() {
        long giaMenu = (long) (this.giaVon / TY_LE_GIA_VON);
        if(this.canTrinhDien) {
            giaMenu += 200000;
        }
        
        return giaMenu;
    }

    public boolean isCanTrinhDien() {
        return canTrinhDien;
    }

    public void setCanTrinhDien(boolean canTrinhDien) {
        this.canTrinhDien = canTrinhDien;
    }

    @Override
    public String toString() {
        return "MonAn{" + "canTrinhDien=" + canTrinhDien + '}';
    }
    
    
}
