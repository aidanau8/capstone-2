package com.pluralsight;

import java.util.ArrayList;

public class Order {
   private ArrayList<OrderItem> items = new ArrayList<>();

   public void addItem( OrderItem item) {
      this.items.add(item);
   }
   public double getTotal() {
      double total = 0;

      for (OrderItem item : items) {
         total += item.getPrice();
      }

      return total;
   }

}
