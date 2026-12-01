package com.pluralsight;
import java.util.ArrayList;

public class Sandwich implements OrderItem {
    private Size size;
    private BreadType bread;
    private ArrayList<RegularTopping> regularToppings = new ArrayList<>();
    private boolean toasted;
    private double price;

    public Sandwich(double price, Size size, BreadType bread) {
        this.price = price;
        this.size = size;
        this.bread = bread;
    }


    public void addRegularTopping(RegularTopping topping) {
        this.regularToppings.add(topping);
    }

    public double getPrice() {
        return this.price;
    }

    public String getDescription() {
        return "Sandwich: " + size + " on " + bread;
    }

}