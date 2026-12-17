package com.example.bt91011;

import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa() {}

    @Override
    public void nhapSach(Scanner scanner) {
        super.nhapSach(scanner);
        System.out.print("Nhập tình trạng (moi/cu): ");
        this.tinhTrang = scanner.nextLine();
    }

    @Override
    public void xuatSach() {
        super.xuatSach();
        System.out.printf("%-10s %-15.2f\n", tinhTrang, thanhTien());
    }

    @Override
    public double thanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }
}