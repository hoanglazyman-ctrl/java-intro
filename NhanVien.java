public class NhanVien {
    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    public NhanVien(String maNhanVien, String hoTen, double luongCoBan){
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        this.luongCoBan = luongCoBan;

    }
    public String getmaNhanVien() {
        return maNhanVien;
    }

    public String getHoTen() {
        return hoTen;
    }
    public double getluongCoBan() {
        return luongCoBan;
    }
    public boolean tangLuong(double phanTram) {
        if (phanTram <= 0 || phanTram > 50)
            return false;
        luongCoBan = luongCoBan + luongCoBan * phanTram/100;
        return true;
    }
    public String layThongTin() {
        return maNhanVien + '-' + hoTen + "- Luong CB:" + luongCoBan;
    }
    public void hienThiThongTin() {
        System.out.println(layThongTin());
    }
}
