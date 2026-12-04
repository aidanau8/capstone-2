package com.pluralsight;

import com.pluralsight.enums.CheeseType;
import com.pluralsight.enums.Size;

public class Cheese {
    private CheeseType type;
    private boolean extra;

    public Cheese(CheeseType type, boolean extra) {
        this.type = type;
        this.extra = extra;
    }

    public CheeseType getType() {
        return type;
    }

    public boolean isExtra() {
        return extra;
    }

    public double getPrice(Size size) {
        double total = 0;

        if ( size == Size.SMALL) {
            total = 0.75;
            if (extra) {
                total += 0.30;
            }
        } else if  ( size == Size.MEDIUM){
            total = 1.50;
            if (extra) {
                total += 0.60;
            }
        }  else if  ( size == Size.LARGE) {
            total = 2.25;
            if (extra) {
                total += 0.90;
            }
        }
            return total;
    }
}
