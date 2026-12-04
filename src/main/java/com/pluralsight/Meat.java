package com.pluralsight;

import com.pluralsight.enums.MeatType;
import com.pluralsight.enums.Size;

public class Meat {
    private MeatType type;
    private boolean extra;

    public Meat(MeatType type, boolean extra) {
        this.type = type;
        this.extra = extra;
    }
    public MeatType getType() {
        return type;
    }

    public boolean isExtra() {
        return extra;
    }

    public double getPrice(Size size) {
        double total = 0;

        if (size == Size.SMALL) {
            total = 1.00;
            if (extra) {
                total += 0.50;
            }
        } else if (size == Size.MEDIUM) {
            total = 2.00;
            if (extra) {
                total += 1.00;
            }
        } else if (size == Size.LARGE) {
            total = 3.00;
            if (extra) {
                total += 1.50;
            }
        }

        return total;
    }
}
