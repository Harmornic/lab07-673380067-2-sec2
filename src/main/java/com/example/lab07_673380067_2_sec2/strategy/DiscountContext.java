package com.example.lab07_673380067_2_sec2.strategy;



public class DiscountContext {

    private DiscountStrategy strategy;

    public void setStrategy(DiscountStrategy strategy) {
        this.strategy = strategy;
    }

    public double executeStrategy(double price) {
        return strategy.calculateDiscount(price);
    }
}
