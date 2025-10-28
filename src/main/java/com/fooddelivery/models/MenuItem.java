package com.fooddelivery.models;

public class MenuItem implements Cloneable {
    private String id;
    private String name;
    private double basePrice;
    private String category;
    private boolean available;
    private String description;

    public MenuItem(String id, String name, double basePrice, String category, String description) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.category = category;
        this.available = true;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getDescription() {
        return description;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "MenuItem[id=" + id + ", name=" + name + ", price=$" + basePrice + ", available=" + available + "]";
    }

    @Override
    public MenuItem clone() {
        return new MenuItem(this.id, this.name, this.basePrice, this.category, this.description);
    }
}
