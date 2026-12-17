package com.example.bt91011;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {}

    public SachThamKhao(String maSach, String nhaXuatBan, double donGia, int soLuong, double thue) {
        super(maSach, nhaXuatBan, donGia, soLuong);
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }
}