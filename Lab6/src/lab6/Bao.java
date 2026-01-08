package lab6;

public class Bao extends TaiLieu{
    private int ngayPhatHanh;

    public Bao(String maTaiLieu, String nhaXuatBan, int soBanPhatHanh, int ngayPhatHanh) {
        super(maTaiLieu, nhaXuatBan, soBanPhatHanh);
        this.ngayPhatHanh = ngayPhatHanh;
    }

    public int getNgayPhatHanh() {
        return ngayPhatHanh;
    }

    public void setNgayPhatHanh(int ngayPhatHanh) {
        this.ngayPhatHanh = ngayPhatHanh;
    }
    
    @Override
    public String toString(){
        String str = super.toString() + 
                    "- The loai: Bao\n" + 
                    "- Ngay phat hanh: " + this.ngayPhatHanh + "\n";
        return str;
    }
    
}
