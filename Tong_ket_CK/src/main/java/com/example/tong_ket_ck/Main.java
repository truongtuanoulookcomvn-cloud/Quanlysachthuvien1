package com.example.tong_ket_ck;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final String FILE = "SACH.TXT";
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static void main(String[] args) {
        // ===== CỘT 1: Tạo đối tượng trong main và hiển thị thông tin =====
        Sach s1 = new SachGiaoKhoa("SGK001", "Toán 12", "Nguyễn Văn A", 2023,
                LocalDate.of(2024, 1, 10), 50000, 10, "NXB Giáo dục", "Mới");
        Sach s2 = new SachThamKhao("STK001", "Vật lý nâng cao", "Trần Thị B", 2022,
                LocalDate.of(2024, 2, 15), 80000, 5, "NXB Khoa học", 10);
        s1.hienThiThongTin();
        System.out.println("----------------------------");
        s2.hienThiThongTin();
        System.out.println("----------------------------");

        Scanner sc = new Scanner(System.in);
        DSSach dsSach = new DSSach();

        try {
            dsSach.docFile(FILE);
        } catch (FileNotFoundException e) {
            System.out.println("Chưa có " + FILE + ", bắt đầu danh sách trống.");
        } catch (IOException e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }

        int chon;
        do {
            menu();
            chon = nhapInt(sc, "Chọn: ");
            try {
                switch (chon) {
                    case 1:
                        themSach(sc, dsSach);
                        break;
                    case 2:
                        suaSach(sc, dsSach);
                        break;
                    case 3:
                        System.out.print("Mã cần xóa: ");
                        dsSach.xoaSach(sc.nextLine().trim());
                        System.out.println("Đã xóa.");
                        break;
                    case 4:
                        System.out.print("Mã cần tìm: ");
                        dsSach.timSach(sc.nextLine().trim()).hienThiThongTin();
                        break;
                    case 5:
                        dsSach.hienThiDanhSach();
                        break;
                    case 6:
                        dsSach.thongKeTongTien();
                        break;
                    case 7:
                        dsSach.trungBinhDonGiaSachThamKhao();
                        break;
                    case 8:
                        System.out.print("Nhà xuất bản: ");
                        dsSach.xuatSachGiaoKhoaTheoNhaXuatBan(sc.nextLine().trim());
                        break;
                    case 9:
                        dsSach.ghiFile(FILE);
                        System.out.println("Đã lưu vào " + FILE);
                        break;
                    case 10:
                        dsSach.docFile(FILE);
                        break;
                    case 0:
                        dsSach.ghiFile(FILE);
                        System.out.println("Đã lưu và thoát.");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            } catch (DuLieuKhongHopLeException | KhongTimThaySachException e) {
                System.out.println("Lỗi nghiệp vụ: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Dữ liệu không hợp lệ: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Lỗi file: " + e.getMessage());
            }
        } while (chon != 0);
        sc.close();
    }

    private static void menu() {
        System.out.println("\n===== QUẢN LÝ THƯ VIỆN =====");
        System.out.println("1. Thêm sách");
        System.out.println("2. Sửa sách");
        System.out.println("3. Xóa sách");
        System.out.println("4. Tìm sách theo mã");
        System.out.println("5. Hiển thị tất cả");
        System.out.println("6. Thống kê tổng tiền");
        System.out.println("7. TB đơn giá sách tham khảo");
        System.out.println("8. Xuất SGK theo NXB");
        System.out.println("9. Ghi file");
        System.out.println("10. Đọc file");
        System.out.println("0. Lưu và thoát");
        System.out.println("=============================");
    }

    private static void themSach(Scanner sc, DSSach dsSach)
            throws DuLieuKhongHopLeException {
        System.out.println("Loại: 1=SGK, 2=STK");
        int loai = nhapInt(sc, "Chọn: ");
        if (loai != 1 && loai != 2) {
            throw new IllegalArgumentException("Loại phải là 1 hoặc 2.");
        }
        System.out.print("Mã sách: ");       String ma = sc.nextLine().trim();
        System.out.print("Tiêu đề: ");       String tieuDe = sc.nextLine().trim();
        System.out.print("Tác giả: ");       String tacGia = sc.nextLine().trim();
        int nam = nhapInt(sc, "Năm xuất bản: ");
        LocalDate ngay = nhapNgay(sc);
        double gia = nhapDouble(sc, "Đơn giá: ");
        int soLuong = nhapInt(sc, "Số lượng: ");
        System.out.print("Nhà xuất bản: ");  String nxb = sc.nextLine().trim();

        Sach s;
        if (loai == 1) {
            System.out.print("Tình trạng (Mới/Cũ): ");
            String tt = sc.nextLine().trim();
            s = new SachGiaoKhoa(ma, tieuDe, tacGia, nam, ngay, gia, soLuong, nxb, tt);
        } else {
            double thue = nhapDouble(sc, "Thuế: ");
            s = new SachThamKhao(ma, tieuDe, tacGia, nam, ngay, gia, soLuong, nxb, thue);
        }
        dsSach.themSach(s);
        System.out.println("Đã thêm.");
    }

    private static void suaSach(Scanner sc, DSSach dsSach)
            throws KhongTimThaySachException, DuLieuKhongHopLeException {
        System.out.print("Mã sách cần sửa: ");
        String maCu = sc.nextLine().trim();
        dsSach.timSach(maCu);

        System.out.println("Nhập thông tin mới:");
        System.out.println("Loại: 1=SGK, 2=STK");
        int loai = nhapInt(sc, "Chọn: ");
        if (loai != 1 && loai != 2) {
            throw new IllegalArgumentException("Loại phải là 1 hoặc 2.");
        }
        System.out.print("Mã sách: ");       String ma = sc.nextLine().trim();
        System.out.print("Tiêu đề: ");       String tieuDe = sc.nextLine().trim();
        System.out.print("Tác giả: ");       String tacGia = sc.nextLine().trim();
        int nam = nhapInt(sc, "Năm xuất bản: ");
        LocalDate ngay = nhapNgay(sc);
        double gia = nhapDouble(sc, "Đơn giá: ");
        int soLuong = nhapInt(sc, "Số lượng: ");
        System.out.print("Nhà xuất bản: ");  String nxb = sc.nextLine().trim();

        Sach moi;
        if (loai == 1) {
            System.out.print("Tình trạng (Mới/Cũ): ");
            moi = new SachGiaoKhoa(ma, tieuDe, tacGia, nam, ngay, gia, soLuong, nxb,
                    sc.nextLine().trim());
        } else {
            double thue = nhapDouble(sc, "Thuế: ");
            moi = new SachThamKhao(ma, tieuDe, tacGia, nam, ngay, gia, soLuong, nxb, thue);
        }
        dsSach.suaSach(maCu, moi);
        System.out.println("Đã sửa.");
    }

    private static int nhapInt(Scanner sc, String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Phải nhập số nguyên.");
            }
        }
    }

    private static double nhapDouble(Scanner sc, String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Phải nhập số.");
            }
        }
    }

    private static LocalDate nhapNgay(Scanner sc) {
        while (true) {
            try {
                System.out.print("Ngày nhập (dd-MM-yyyy): ");
                return LocalDate.parse(sc.nextLine().trim(), FMT);
            } catch (DateTimeParseException e) {
                System.out.println("Sai định dạng. Ví dụ: 15-09-2026.");
            }
        }
    }
}