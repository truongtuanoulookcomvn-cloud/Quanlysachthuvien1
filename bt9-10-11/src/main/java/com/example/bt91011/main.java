package com.example.bt91011;

public class main {
    public static void main(String[] args) {
        Shape rect = new Rectangle("Red", 5, 10);
        System.out.println(rect.toString());

        Shape tri = new Triangle("Blue", 8, 4);
        System.out.println(tri.toString());
    }
}