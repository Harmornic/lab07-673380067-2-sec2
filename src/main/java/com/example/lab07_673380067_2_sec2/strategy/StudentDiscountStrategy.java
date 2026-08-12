package com.example.lab07_673380067_2_sec2.strategy;

public class StudentDiscountStrategy implements DiscountStrategy {

    @Override
    public double calculateDiscount(double price) {
        return price * 0.90;
    }
}