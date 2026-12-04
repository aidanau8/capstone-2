package com.pluralsight;

import com.pluralsight.enums.ChipType;

public class Chip implements OrderItem {
    private ChipType type;

    public Chip(ChipType type) {
        this.type = type;
    }

    @Override
    public double getPrice() {
        return 1.50;
    }

    @Override
    public String getDescription() {
        return "Chips: " + type;
    }
}