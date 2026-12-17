package com.example.bt91011;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa() {}

    public SachGiaoKhoa(String maSach, String nhaXuatBan, double donGia, int soLuong, String tinhTrang) {
        super(maSach, nhaXuatBan, donGia, soLuong);
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }
}