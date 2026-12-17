package com.example.bt91011;

import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {}

    @Override
    public void nhapSach(Scanner scanner) {
        super.nhapSach(scanner);
        System.out.print("Nhập thuế: ");
        this.thue = Double.parseDouble(scanner.nextLine());
    }

    @Override
    public void xuatSach() {
        super.xuatSach();
        System.out.printf("%-10.2f %-15.2f\n", thue, thanhTien());
    }

    @Override
    public double thanhTien() {
        return soLuong * donGia + thue;
    }
}