package com.pluralsight;

import java.util.ArrayList;

public class Order {
   private ArrayList<OrderItem> items = new ArrayList<>();

   public void addItem(OrderItem item) {
      this.items.add(item);
   }

   public double getTotal() {
      double total = 0;

      for (OrderItem item : items) {
         total += item.getPrice();
      }

      return total;
   }

   public boolean isEmpty() {
      return items.isEmpty();
   }

   public String getDescription() {
      StringBuilder sb = new StringBuilder();

      for (OrderItem item : items) {
         sb.append(item.getDescription());
         sb.append(String.format("%nItem price: $%.2f%n%n", item.getPrice()));
      }

      return sb.toString();
   }
}