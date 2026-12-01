package com.pluralsight;
import java.util.ArrayList;

public class Sandwich implements OrderItem {
    private Size size;
    private BreadType bread;
    private ArrayList<Topping> toppings = new ArrayList<>();
    private boolean toasted;
    private double price;

    public Sandwich(double price, Size size, BreadType bread) {
        this.price = price;
        this.size = size;
        this.bread = bread;
    }

    public void addTopping(Topping topping) {
        this.toppings.add(topping);
    }

    public double getPrice() {
        return this.price;
    }

    public String getDescription() {
        return "Sandwich: " + size + " on " + bread;
    }

}