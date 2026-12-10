package com.example.bt9;

public class Main {
    public static void main(String[] args) {

        Shape rect = new Rectangle("Red", 5, 10);
        System.out.println(rect.toString());

        Shape tri = new Triangle("Blue", 8, 4);
        System.out.println(tri.toString());
    }
}