package com.example.bt91011;

import java.util.ArrayList;

public class MainInterface {
    public static void main(String[] args) {
        // Tạo danh sách quản lý sách
        ArrayList<Sach> thuVien = new ArrayList<>();

        // Thêm sách vào thư viện
        thuVien.add(new SachGiaoKhoa("SGK01", "NXB Tre", 50000, 10, "moi"));
        thuVien.add(new SachGiaoKhoa("SGK02", "NXB Kim Dong", 40000, 5, "cu"));
        thuVien.add(new SachThamKhao("STK01", "NXB Giao Duc", 60000, 3, 5000));
        thuVien.add(new SachThamKhao("STK02", "NXB Tre", 70000, 2, 10000));

        double tongTien = 0;

        System.out.println("=== DANH SÁCH SÁCH TRONG THƯ VIỆN ===");
        for (Sach s : thuVien) {
            s.hienThi();
            double thanhTien = s.tinhThanhTien(); // Gọi phương thức từ Interface
            System.out.println("Thành tiền: " + thanhTien);

            tongTien += thanhTien; // Cộng dồn vào tổng tiền
        }

        System.out.println("\n=================================");
        System.out.println("TỔNG TIỀN CỦA TẤT CẢ SÁCH: " + tongTien);
    }
}