package com.example.bt9;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySach {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Sach> danhSachSach = new ArrayList<>();

        System.out.print("Nhập số lượng sách giáo khoa: ");
        int n1 = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < n1; i++) {
            System.out.println("--- Nhập SGK thứ " + (i + 1) + " ---");
            Sach s = new SachGiaoKhoa();
            s.nhapSach(scanner);
            danhSachSach.add(s);
        }

        System.out.print("Nhập số lượng sách tham khảo: ");
        int n2 = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < n2; i++) {
            System.out.println("--- Nhập STK thứ " + (i + 1) + " ---");
            Sach s = new SachThamKhao();
            s.nhapSach(scanner);
            danhSachSach.add(s);
        }

        // Yêu cầu: Xuất danh sách
        System.out.println("\n=== DANH SÁCH SÁCH ===");
        System.out.printf("%-10s %-15s %-10s %-10s %-15s %-10s %-15s\n",
                "Mã Sách", "Ngày Nhập", "Đơn Giá", "Số Lượng", "Nhà XB", "Thuộc Tính", "Thành Tiền");

        double tongSGK = 0, tongSTK = 0;
        double tongDonGiaSTK = 0;
        int countSTK = 0;

        for (Sach s : danhSachSach) {
            s.xuatSach(); // Tính đa hình: tự gọi đúng hàm của lớp con

            if (s instanceof SachGiaoKhoa) {
                tongSGK += s.thanhTien();
            } else if (s instanceof SachThamKhao) {
                tongSTK += s.thanhTien();
                tongDonGiaSTK += s.getDonGia();
                countSTK++;
            }
        }

        // Yêu cầu: Tính tổng thành tiền từng loại
        System.out.printf("\nTổng thành tiền Sách Giáo Khoa: %.2f\n", tongSGK);
        System.out.printf("Tổng thành tiền Sách Tham Khảo: %.2f\n", tongSTK);

        // Yêu cầu: Trung bình cộng đơn giá sách tham khảo
        if (countSTK > 0) {
            System.out.printf("Trung bình cộng đơn giá Sách Tham Khảo: %.2f\n", tongDonGiaSTK / countSTK);
        } else {
            System.out.println("Không có sách tham khảo nào.");
        }

        // Yêu cầu: Xuất SGK của nhà xuất bản X
        System.out.print("\nNhập tên nhà xuất bản cần tìm (VD: NXB Tre): ");
        String nxbCanTim = scanner.nextLine();
        System.out.println("--- Sách Giáo Khoa của NXB " + nxbCanTim + " ---");
        boolean timThay = false;
        for (Sach s : danhSachSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxbCanTim)) {
                s.xuatSach();
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Không tìm thấy sách giáo khoa nào của NXB này.");
        }
    }
}