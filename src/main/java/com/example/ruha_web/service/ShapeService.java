package com.example.ruha_web.service;

import org.springframework.stereotype.Service;

@Service
public class ShapeService {

    public double circleArea(double radius) {
        validate(radius);
        return Math.PI * radius * radius;
    }

    public double squareArea(double side) {
        validate(side);
        return side * side;
    }

    public double rectangleArea(double length, double width) {
        validate(length);
        validate(width);
        return length * width;
    }

    public double triangleArea(double base, double height) {
        validate(base);
        validate(height);
        return 0.5 * base * height;
    }

    public double parallelogramArea(double base, double height) {
        validate(base);
        validate(height);
        return base * height;
    }

    private void validate(double value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Values must be positive");
        }
    }
}
