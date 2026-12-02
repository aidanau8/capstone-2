package com.pluralsight;

import java.util.Scanner;

public class UserInterface {

    public void display() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to the Deli!");

        while (running) {
            System.out.println("\n--- Home Menu ---");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                startNewOrder(scanner);
            } else if (choice.equals("0")) {
                running = false;
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void startNewOrder(Scanner scanner) {
        boolean orderActive = true;

        while (orderActive) {
            System.out.println("\n--- Order Menu ---");
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                case "2":
                case "3":
                case "4":
                    System.out.println("This option is not ready yet.");
                    break;

                case "0":
                    orderActive = false;
                    System.out.println("Returning to Home Menu.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}