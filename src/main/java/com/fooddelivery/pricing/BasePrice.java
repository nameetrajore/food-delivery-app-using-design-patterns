package com.fooddelivery.pricing;

public class BasePrice implements Price {

    private double baseAmount;
    private String description;

    public BasePrice(double price, String description) {
        this.baseAmount = price;
        this.description = description;
    }

    @Override
    public double getPrice() {
        return baseAmount;
    }

    @Override
    public String getDescription() {
        return description;
    }
}
