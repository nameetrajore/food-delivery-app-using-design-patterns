package com.fooddelivery.pricing;

public class DeliveryDecorator extends PriceDecorator {
    private double deliveryFee;

    public DeliveryDecorator(Price price, double deliveryFee) {
        super(price);
        this.deliveryFee = deliveryFee;
    }

    @Override
    public double getPrice() {
        return wrappedPrice.getPrice() + deliveryFee;
    }

    @Override
    public String getDescription() {
        return wrappedPrice.getDescription() + " + Delivery($" + deliveryFee + ")";
    }
}
