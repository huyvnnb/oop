package bai3;

/**
 *
 * @author ASUS
 */
public abstract class SanPham {
    protected String maSanPham;
    protected String tenSanPham;
    protected long giaBan;

    public SanPham(String maSanPham, String tenSanPham, long giaBan) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.giaBan = giaBan;
    }
    
    public abstract void inThongTin();

    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public long getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(long giaBan) {
        this.giaBan = giaBan;
    }
    
    
}
