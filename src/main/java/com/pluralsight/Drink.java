package com.pluralsight;

public class Drink implements OrderItem {
    private Size size;
    private String flavor;

    public Drink(Size size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    @Override
    public double getPrice() {
        if (size == Size.SMALL) {
            return 2.00;
        } else if (size == Size.MEDIUM) {
            return 2.50;
        }

        return 3.00;
    }

    @Override
    public String getDescription() {
        return size + " drink: " + flavor;
    }
}