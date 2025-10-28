package com.fooddelivery.pricing;

public abstract class PriceDecorator implements Price {
    protected Price wrappedPrice;

    public PriceDecorator(Price price) {
        this.wrappedPrice = price;
    }

    @Override
    public double getPrice() {
        return wrappedPrice.getPrice();
    }

    @Override
    public String getDescription() {
        return wrappedPrice.getDescription();
    }
}
