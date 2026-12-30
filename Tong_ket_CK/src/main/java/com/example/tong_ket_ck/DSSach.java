package com.example.tong_ket_ck;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> danhSachSach = new ArrayList<>();

    public ArrayList<Sach> getDanhSachSach() {
        return danhSachSach;
    }

    // ===== THÊM =====
    public void themSach(Sach sach) throws DuLieuKhongHopLeException {
        if (sach == null) {
            throw new DuLieuKhongHopLeException("Sách không được null.");
        }
        if (timViTriTheoMa(sach.getMaSach()) != -1) {
            throw new DuLieuKhongHopLeException("Mã sách đã tồn tại: " + sach.getMaSach());
        }
        danhSachSach.add(sach);
    }

    // ===== SỬA =====
    public void suaSach(String maSach, Sach sachMoi)
            throws KhongTimThaySachException, DuLieuKhongHopLeException {
        int viTri = timViTriTheoMa(maSach);
        if (viTri == -1) {
            throw new KhongTimThaySachException("Không tìm thấy sách mã " + maSach);
        }
        if (sachMoi == null) {
            throw new DuLieuKhongHopLeException("Thông tin sách mới không hợp lệ.");
        }
        int viTriTrung = timViTriTheoMa(sachMoi.getMaSach());
        if (viTriTrung != -1 && viTriTrung != viTri) {
            throw new DuLieuKhongHopLeException("Mã sách mới đã tồn tại.");
        }
        danhSachSach.set(viTri, sachMoi);
    }

    // ===== XÓA =====
    public void xoaSach(String maSach) throws KhongTimThaySachException {
        int viTri = timViTriTheoMa(maSach);
        if (viTri == -1) {
            throw new KhongTimThaySachException("Không tìm thấy sách mã " + maSach);
        }
        danhSachSach.remove(viTri);
    }

    // ===== TÌM =====
    public Sach timSach(String maSach) throws KhongTimThaySachException {
        int viTri = timViTriTheoMa(maSach);
        if (viTri == -1) {
            throw new KhongTimThaySachException("Không tìm thấy sách mã " + maSach);
        }
        return danhSachSach.get(viTri);
    }

    private int timViTriTheoMa(String maSach) {
        for (int i = 0; i < danhSachSach.size(); i++) {
            if (danhSachSach.get(i).getMaSach().equalsIgnoreCase(maSach)) {
                return i;
            }
        }
        return -1;
    }

    // ===== HIỂN THỊ =====
    public void hienThiDanhSach() {
        if (danhSachSach.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        for (Sach s : danhSachSach) {
            s.hienThiThongTin();
            System.out.println("----------------------------");
        }
    }

    // ===== THỐNG KÊ =====
    public void thongKeTongTien() {
        double tongSGK = 0, tongSTK = 0;
        for (Sach s : danhSachSach) {
            if (s instanceof SachGiaoKhoa) {
                tongSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongSTK += s.tinhThanhTien();
            }
        }
        System.out.println("Tổng tiền sách giáo khoa: " + tongSGK);
        System.out.println("Tổng tiền sách tham khảo: " + tongSTK);
        System.out.println("Tổng tiền tất cả sách: " + (tongSGK + tongSTK));
    }

    public void trungBinhDonGiaSachThamKhao() {
        double tong = 0;
        int dem = 0;
        for (Sach s : danhSachSach) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            System.out.println("Không có sách tham khảo.");
        } else {
            System.out.println("Trung bình đơn giá sách tham khảo: " + (tong / dem));
        }
    }

    public void xuatSachGiaoKhoaTheoNhaXuatBan(String nxb) {
        boolean co = false;
        for (Sach s : danhSachSach) {
            if (s instanceof SachGiaoKhoa
                    && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                s.hienThiThongTin();
                System.out.println("----------------------------");
                co = true;
            }
        }
        if (!co) {
            System.out.println("Không có sách giáo khoa của NXB " + nxb);
        }
    }

    // ===== GHI FILE =====
    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : danhSachSach) {
                bw.write(s.toFileLine());
                bw.newLine();
            }
        }
    }

    // ===== ĐỌC FILE =====
    public void docFile(String tenFile) throws IOException {
        ArrayList<Sach> tam = new ArrayList<>();
        int soDongLoi = 0;
        int soDong = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                soDong++;
                try {
                    String[] p = line.split("\\|", -1);
                    if (p.length != 10) {
                        throw new IllegalArgumentException("Sai số trường (" + p.length + ")");
                    }

                    String loai = p[0];
                    String ma = p[1];
                    String tieuDe = p[2];
                    String tacGia = p[3];
                    int nam = Integer.parseInt(p[4]);
                    LocalDate ngay = LocalDate.parse(p[5]);
                    double gia = Double.parseDouble(p[6]);
                    int soLuong = Integer.parseInt(p[7]);
                    String nxb = p[8];

                    Sach s;
                    if ("SGK".equals(loai)) {
                        s = new SachGiaoKhoa(ma, tieuDe, tacGia, nam, ngay, gia, soLuong, nxb, p[9]);
                    } else if ("STK".equals(loai)) {
                        s = new SachThamKhao(ma, tieuDe, tacGia, nam, ngay, gia, soLuong, nxb,
                                Double.parseDouble(p[9]));
                    } else {
                        throw new IllegalArgumentException("Loại sách không hợp lệ: " + loai);
                    }

                    for (Sach x : tam) {
                        if (x.getMaSach().equalsIgnoreCase(s.getMaSach())) {
                            throw new IllegalArgumentException("Mã sách bị trùng: " + s.getMaSach());
                        }
                    }
                    tam.add(s);
                } catch (Exception e) {
                    soDongLoi++;
                    System.out.println("Bỏ qua dòng " + soDong + ": " + e.getMessage());
                }
            }
        }

        danhSachSach = tam;
        System.out.println("Đọc được " + danhSachSach.size() + " sách.");
        if (soDongLoi > 0) {
            System.out.println("Có " + soDongLoi + " dòng lỗi bị bỏ qua.");
        }
    }
}