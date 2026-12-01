package com.pluralsight;

public class Main {
    public static void main(String[] args) {

        Sandwich sandwich = new Sandwich(Size.MEDIUM, BreadType.WHITE);

        sandwich.addMeat(new Meat(MeatType.HAM, false));
        sandwich.addCheese(new Cheese(CheeseType.CHEDDAR, true));

        System.out.printf("Sandwich price: $%.2f%n", sandwich.getPrice());
    }
}
