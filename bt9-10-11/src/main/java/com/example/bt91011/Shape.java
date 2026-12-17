package com.example.bt91011;

public abstract class Shape {
    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public abstract double getArea();

    @Override
    public String toString() {
        return "Shape[color=" + color + "]";
    }

    public String getColor() {
        return color;
    }
}