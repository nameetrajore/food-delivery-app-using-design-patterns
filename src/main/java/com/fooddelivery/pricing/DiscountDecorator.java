package com.fooddelivery.pricing;

public class DiscountDecorator extends PriceDecorator {
    private double discountRate;

    public DiscountDecorator(Price price, double discountRate) {
        super(price);
        this.discountRate = discountRate;
    }

    @Override
    public double getPrice() {
        return wrappedPrice.getPrice() * (1 - discountRate / 100);
    }

    @Override
    public String getDescription() {
        return wrappedPrice.getDescription() + " - Discount(" + discountRate + "%)";
    }

}
