package com.fooddelivery.pricing;

public class TaxDecorator extends PriceDecorator {
    private double taxRate;

    public TaxDecorator(Price price, double taxRate) {
        super(price);
        this.taxRate = taxRate;
    }

    @Override
    public double getPrice() {
        return wrappedPrice.getPrice() * (1 + taxRate / 100);
    }

    @Override
    public String getDescription() {
        return wrappedPrice.getDescription() + " + Tax(" + taxRate + "%)";
    }
}
