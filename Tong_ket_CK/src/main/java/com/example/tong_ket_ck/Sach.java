package com.example.tong_ket_ck;

import java.time.LocalDate;
import java.time.Year;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private LocalDate ngayNhap;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;

    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                LocalDate ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        setMaSach(maSach);
        setTieuDe(tieuDe);
        setTacGia(tacGia);
        setNamXuatBan(namXuatBan);
        setNgayNhap(ngayNhap);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNhaXuatBan(nhaXuatBan);
    }

    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = kiemTraChuoi(maSach, "Mã sách"); }

    public String getTieuDe() { return tieuDe; }
    public void setTieuDe(String tieuDe) { this.tieuDe = kiemTraChuoi(tieuDe, "Tiêu đề"); }

    public String getTacGia() { return tacGia; }
    public void setTacGia(String tacGia) { this.tacGia = kiemTraChuoi(tacGia, "Tác giả"); }

    public int getNamXuatBan() { return namXuatBan; }
    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Year.now().getValue();
        if (namXuatBan <= 0 || namXuatBan > namHienTai) {
            throw new IllegalArgumentException("Năm xuất bản phải > 0 và <= " + namHienTai);
        }
        this.namXuatBan = namXuatBan;
    }

    public LocalDate getNgayNhap() { return ngayNhap; }
    public void setNgayNhap(LocalDate ngayNhap) {
        if (ngayNhap == null || ngayNhap.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Ngày nhập không hợp lệ.");
        }
        this.ngayNhap = ngayNhap;
    }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) {
        if (donGia <= 0) throw new IllegalArgumentException("Đơn giá phải > 0.");
        this.donGia = donGia;
    }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) {
        if (soLuong < 0) throw new IllegalArgumentException("Số lượng không được âm.");
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = kiemTraChuoi(nhaXuatBan, "Nhà xuất bản");
    }

    private String kiemTraChuoi(String giaTri, String tenTruong) {
        if (giaTri == null || giaTri.trim().isEmpty() || giaTri.contains("|")) {
            throw new IllegalArgumentException(tenTruong + " không được rỗng hoặc chứa '|'.");
        }
        return giaTri.trim();
    }

    // Phương thức trừu tượng
    public abstract String getLoaiSach();
    public abstract String getDuLieuRieng();
    public abstract void hienThiThongTin();

    // Ghi file: mỗi dòng 10 trường phân cách '|'
    public String toFileLine() {
        return getLoaiSach() + "|" + maSach + "|" + tieuDe + "|" + tacGia + "|"
                + namXuatBan + "|" + ngayNhap + "|" + donGia + "|" + soLuong + "|"
                + nhaXuatBan + "|" + getDuLieuRieng();
    }

    @Override
    public String toString() {
        return "Mã sách: " + maSach
                + "\nTiêu đề: " + tieuDe
                + "\nTác giả: " + tacGia
                + "\nNăm xuất bản: " + namXuatBan
                + "\nNgày nhập: " + ngayNhap
                + "\nĐơn giá: " + donGia
                + "\nSố lượng: " + soLuong
                + "\nNhà xuất bản: " + nhaXuatBan;
    }
}