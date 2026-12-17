package com.example.bt91011;

public abstract class Sach implements IThanhTien {
    protected String maSach;
    protected String nhaXuatBan;
    protected double donGia;
    protected int soLuong;

    public Sach() {}

    public Sach(String maSach, String nhaXuatBan, double donGia, int soLuong) {
        this.maSach = maSach;
        this.nhaXuatBan = nhaXuatBan;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public void hienThi() {
        System.out.print("Mã: " + maSach + " | NXB: " + nhaXuatBan + " | Đơn giá: " + donGia + " | SL: " + soLuong + " | ");
    }
}