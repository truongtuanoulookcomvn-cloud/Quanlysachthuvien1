package com.example.bt91011;

public abstract class Sach {
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach() {}

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    // Phương thức trừu tượng tính thành tiền
    public abstract double thanhTien();

    public void nhapSach(java.util.Scanner scanner) {
        System.out.print("Nhập mã sách: ");
        this.maSach = scanner.nextLine();
        System.out.print("Nhập ngày nhập (dd/mm/yyyy): ");
        this.ngayNhap = scanner.nextLine();
        System.out.print("Nhập đơn giá: ");
        this.donGia = Double.parseDouble(scanner.nextLine());
        System.out.print("Nhập số lượng: ");
        this.soLuong = Integer.parseInt(scanner.nextLine());
        System.out.print("Nhập nhà xuất bản: ");
        this.nhaXuatBan = scanner.nextLine();
    }

    public void xuatSach() {
        System.out.printf("%-10s %-15s %-10.2f %-10d %-15s ", maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }
}