package com.fooddelivery.models;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    private String id; // Unique identifier
    private String name; // Restaurant name (e.g., "Pizza Palace")
    private String cuisine; // Cuisine type (e.g., "Italian", "Chinese")
    private boolean isOpen; // Is restaurant open? (default: true)
    private List<MenuItem> menu; // List of menu items
    private String location; // Address/location

    public Restaurant(String id, String name, String cuisine, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.menu = new ArrayList<>();
        this.isOpen = true;
        this.cuisine = cuisine;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public List<MenuItem> getMenu() {
        return menu;
    }

    public String getCuisine() {
        return cuisine;
    }

    public String getLocation() {
        return location;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean isOpen) {
        this.isOpen = isOpen;
    }

    public void addMenuItem(MenuItem menuItem) {
        menu.add(menuItem);
    }

    public MenuItem findMenuItem(String itemId) {
        for (MenuItem menuItem : menu) {
            if (menuItem.getId().equals(itemId)) {
                return menuItem;
            }
        }

        return null;
    }

    @Override
    public String toString() {
        return "Restaurant[id=" + id + ", name=" + name + ", cuisine=" + cuisine + ", open=" + isOpen + "]";
    }

}
