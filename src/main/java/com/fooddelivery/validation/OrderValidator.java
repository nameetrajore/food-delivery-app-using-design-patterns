package com.fooddelivery.validation;

import com.fooddelivery.models.Order;

public abstract class OrderValidator {
    protected OrderValidator nextValidator;

    public void setNextValidator(OrderValidator nextValidator) {
        this.nextValidator = nextValidator;
    }

    public abstract boolean validate(Order order);
}
