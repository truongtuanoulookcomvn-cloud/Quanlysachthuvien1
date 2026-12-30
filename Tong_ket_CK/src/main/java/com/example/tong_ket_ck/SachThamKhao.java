package com.example.tong_ket_ck;

import java.time.LocalDate;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        LocalDate ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, double thue) {
        super(maSach, tieuDe, tacGia, namXuatBan, ngayNhap, donGia, soLuong, nhaXuatBan);
        setThue(thue);
    }

    public double getThue() { return thue; }

    public void setThue(double thue) {
        if (thue < 0) throw new IllegalArgumentException("Thuế không được âm.");
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String getLoaiSach() { return "STK"; }

    @Override
    public String getDuLieuRieng() { return String.valueOf(thue); }

    @Override
    public void hienThiThongTin() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "===== SÁCH THAM KHẢO =====\n" + super.toString()
                + "\nThuế: " + thue
                + "\nThành tiền: " + tinhThanhTien();
    }
}