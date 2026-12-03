package com.pluralsight;

import java.util.Scanner;

public class UserInterface {

    public void display() {
        Scanner scanner = new Scanner(System.in);
        boolean done = false;

        String menuPrompt = """
                
                --- Home Menu ---
                1) New Order
                0) Exit
                Enter your choice:
                """;

        System.out.println("Welcome to the Deli!");

        do {
            System.out.print(menuPrompt);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> startNewOrder(scanner);
                case "0" -> {
                    done = true;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (!done);
    }

    private void startNewOrder(Scanner scanner) {
        Order currentOrder = new Order();
        boolean done = false;

        String menuPrompt = """
                
                --- Order Menu ---
                1) Add Sandwich
                2) Add Drink
                3) Add Chips
                4) Checkout
                0) Cancel Order
                Enter your choice:
                """;

        do {
            System.out.printf("%nCurrent total: $%.2f%n",
                    currentOrder.getTotal());
            System.out.print(menuPrompt);

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "2" -> addDrink(scanner, currentOrder);

                case "1", "3", "4" ->
                        System.out.println("This option is not ready yet.");

                case "0" -> {
                    done = true;
                    System.out.println("Returning to Home Menu.");
                }

                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (!done);
    }

    private void addDrink(Scanner scanner, Order currentOrder) {
        String drinkMenu = """
            ----- Choose Your Drink -----
            1) Coke
            2) Sprite
            3) Fanta
            4) Lemonade
            5) Water
            6) Pellegrino
            0) Back
            Enter your choice:
            """;
        System.out.print(drinkMenu);
        String drinkChoice = scanner.nextLine().trim();
    }

}