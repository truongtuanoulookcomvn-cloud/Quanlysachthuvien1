package com.example.tong_ket_ck;

import java.time.LocalDate;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        LocalDate ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, String tinhTrang) {
        super(maSach, tieuDe, tacGia, namXuatBan, ngayNhap, donGia, soLuong, nhaXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() { return tinhTrang; }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null) {
            throw new IllegalArgumentException("Tình trạng không được rỗng.");
        }
        String t = tinhTrang.trim().toLowerCase();
        if (t.equals("mới") || t.equals("moi")) {
            this.tinhTrang = "Mới";
        } else if (t.equals("cũ") || t.equals("cu")) {
            this.tinhTrang = "Cũ";
        } else {
            throw new IllegalArgumentException("Tình trạng chỉ nhận Mới/Moi hoặc Cũ/Cu.");
        }
    }

    @Override
    public double tinhThanhTien() {
        return tinhTrang.equals("Mới")
                ? getSoLuong() * getDonGia()
                : getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String getLoaiSach() { return "SGK"; }

    @Override
    public String getDuLieuRieng() { return tinhTrang; }

    @Override
    public void hienThiThongTin() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "===== SÁCH GIÁO KHOA =====\n" + super.toString()
                + "\nTình trạng: " + tinhTrang
                + "\nThành tiền: " + tinhThanhTien();
    }
}