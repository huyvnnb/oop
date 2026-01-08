package lab6;

public class TaiLieu {
    protected String maTaiLieu;
    protected String nhaXuatBan;
    protected int soBanPhatHanh;

    public TaiLieu(String maTaiLieu, String nhaXuatBan, int soBanPhatHanh) {
        this.maTaiLieu = maTaiLieu;
        this.nhaXuatBan = nhaXuatBan;
        this.soBanPhatHanh = soBanPhatHanh;
    }
    

    public String getMaTaiLieu() {
        return maTaiLieu;
    }

    public void setMaTaiLieu(String maTaiLieu) {
        this.maTaiLieu = maTaiLieu;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public int getSoBanPhatHanh() {
        return soBanPhatHanh;
    }

    public void setSoBanPhatHanh(int soBanPhatHanh) {
        this.soBanPhatHanh = soBanPhatHanh;
    }

    @Override
    public String toString() {
        String str = "=========================================\n" + 
                       "Thong tin tai lieu " + this.maTaiLieu + "\n" +
                       "- Ma tai lieu: " + this.maTaiLieu + "\n" +
                       "- Nha xuat ban: " + this.nhaXuatBan + "\n" +
                       "- So ban phat hanh: " + this.soBanPhatHanh + "\n";
        return str;
    }
        
    
}
