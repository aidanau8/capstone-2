package com.pluralsight;

import com.pluralsight.enums.BreadType;
import com.pluralsight.enums.RegularTopping;
import com.pluralsight.enums.Size;
import com.pluralsight.enums.SauceType;

import java.util.ArrayList;

public class Sandwich implements OrderItem {
    private Size size;
    private BreadType bread;
    private ArrayList<RegularTopping> regularToppings = new ArrayList<>();
    private ArrayList<Meat> meats = new ArrayList<>();
    private ArrayList<Cheese> cheeses = new ArrayList<>();
    private ArrayList<SauceType> sauces = new ArrayList<>();
    private boolean toasted;

    public Sandwich(Size size, BreadType bread) {
        this.size = size;
        this.bread = bread;
    }

    public void addRegularTopping(RegularTopping topping) {
        if (!this.regularToppings.contains(topping)) {
            this.regularToppings.add(topping);
        }
    }
    // Allow each meat type only once per sandwich
    public void addMeat(Meat meat) {
        for (Meat existingMeat : meats) {
            if (existingMeat.getType() == meat.getType()) {
                return;
            }
        }

        meats.add(meat);
    }

    public void addCheese(Cheese cheese) {
        for (Cheese existingCheese : cheeses) {
            if (existingCheese.getType() == cheese.getType()) {
                return;
            }
        }

        this.cheeses.add(cheese);
    }

    public void addSauce(SauceType sauce) {
        if (!sauces.contains(sauce)) {
            sauces.add(sauce);
        }
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    @Override
    public double getPrice() {
        double total = 0;

        if (size == Size.SMALL) {
            total = 5.50;
        } else if (size == Size.MEDIUM) {
            total = 7.00;
        } else if (size == Size.LARGE) {
            total = 8.50;
        }

        for (Meat meat : meats) {
            total += meat.getPrice(size);
        }

        for (Cheese cheese : cheeses) {
            total += cheese.getPrice(size);
        }

        return total;
    }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder();

        sb.append("Sandwich: ").append(size);
        sb.append(" on ").append(bread);

        for (RegularTopping topping : regularToppings) {
            sb.append("\nTopping: ").append(topping);
        }

        for (Meat meat : meats) {
            sb.append("\nMeat: ");
            if (meat.isExtra()) {
                sb.append("Extra ");
            }
            sb.append(meat.getType());
        }

        for (Cheese cheese : cheeses) {
            sb.append("\nCheese: ");
            if (cheese.isExtra()) {
                sb.append("Extra ");
            }
            sb.append(cheese.getType());
        }

        for (SauceType sauce : sauces) {
            sb.append("\nSauce: ").append(sauce);
        }

        sb.append("\nToasted: ").append(toasted ? "Yes" : "No");

        return sb.toString();
    }
}