package com.pluralsight;

import com.pluralsight.enums.BreadType;
import com.pluralsight.enums.DrinkFlavor;
import com.pluralsight.enums.Size;
import com.pluralsight.enums.MeatType;
import com.pluralsight.enums.CheeseType;
import com.pluralsight.enums.RegularTopping;
import com.pluralsight.enums.SauceType;
import com.pluralsight.enums.ChipType;
import java.io.IOException;
import java.nio.file.Path;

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
            System.out.print(currentOrder.getDescription());

            System.out.printf("%nCurrent total: $%.2f%n",
                    currentOrder.getTotal());

            System.out.print(menuPrompt);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addSandwich(scanner, currentOrder);

                case "2" -> addDrink(scanner, currentOrder);

                case "3" -> addChips(scanner, currentOrder);

                case "4" -> done = checkout(scanner, currentOrder);

                case "0" -> {
                    done = true;
                    System.out.println("Returning to Home Menu.");
                }

                default ->
                        System.out.println("Invalid choice. Try again.");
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

        DrinkFlavor flavor;

        switch (drinkChoice) {
            case "1" -> flavor = DrinkFlavor.COKE;
            case "2" -> flavor = DrinkFlavor.SPRITE;
            case "3" -> flavor = DrinkFlavor.FANTA;
            case "4" -> flavor = DrinkFlavor.LEMONADE;
            case "5" -> flavor = DrinkFlavor.WATER;
            case "6" -> flavor = DrinkFlavor.PELLEGRINO;
            case "0" -> {
                return;
            }
            default -> {
                System.out.println("Invalid drink choice.");
                return;
            }
        }

        String sizeMenu = """
        
        --- Choose Your Size ---
        1) Small  — $2.00
        2) Medium — $2.50
        3) Large  — $3.00
        0) Back to Order Menu
        Enter your choice:
        """;

        System.out.print(sizeMenu);
        String sizeChoice = scanner.nextLine().trim();
        Size size;

        switch (sizeChoice) {
            case "1" -> size = Size.SMALL;
            case "2" -> size = Size.MEDIUM;
            case "3" -> size = Size.LARGE;
            case "0" -> {
                return;
            }
            default -> {
                System.out.println("Invalid size choice.");
                return;
            }
        }

        Drink drink = new Drink(size, flavor);
        currentOrder.addItem(drink);

        System.out.printf("Added: %s for $%.2f%n",
                drink.getDescription(), drink.getPrice());
    }

    private void addChips(Scanner scanner, Order currentOrder) {
        String chipsMenu = """
            
            --- Choose Your Chips ---
            All chips: $1.50
            
            1) Original
            2) BBQ
            3) Sour Cream & Onion
            0) Back
            Enter your choice:
            """;

        while (true) {
            System.out.print(chipsMenu);
            String choice = scanner.nextLine().trim();

            ChipType type;

            switch (choice) {
                case "1" -> type = ChipType.ORIGINAL;
                case "2" -> type = ChipType.BBQ;
                case "3" -> type = ChipType.SOUR_CREAM_ONION;
                case "0" -> {
                    return;
                }
                default -> {
                    System.out.println("Invalid choice. Try again.");
                    continue;
                }
            }

            Chip chip = new Chip(type);
            currentOrder.addItem(chip);

            System.out.println("Chips added to your order.");
            return;
        }
    }
    private BreadType chooseBread(Scanner scanner) {
        String breadMenu = """
            
            --- Choose Your Bread ---
            1) White
            2) Wheat
            3) Rye
            4) Wrap
            Enter your choice:
            """;

        while (true) {
            System.out.print(breadMenu);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    return BreadType.WHITE;
                }
                case "2" -> {
                    return BreadType.WHEAT;
                }
                case "3" -> {
                    return BreadType.RYE;
                }
                case "4" -> {
                    return BreadType.WRAP;
                }
                default ->
                        System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private Size chooseSize(Scanner scanner) {
        String sizeMenu = """
            
            --- Choose Your Sandwich Size ---
            1) Small  (4")  — $5.50
            2) Medium (8")  — $7.00
            3) Large  (12") — $8.50
            Prices before meat and cheese.
            Enter your choice:
            """;

        while (true) {
            System.out.print(sizeMenu);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    return Size.SMALL;
                }
                case "2" -> {
                    return Size.MEDIUM;
                }
                case "3" -> {
                    return Size.LARGE;
                }
                default ->
                        System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private boolean chooseExtraMeat(Scanner scanner) {
        String portionMenu = """
        
        --- Would You Like an Extra Portion? ---
        1) Yes
        2) No
        Enter your choice:
        """;

        while (true) {
            System.out.print(portionMenu);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    return true;
                }
                case "2" -> {
                    return false;
                }
                default ->
                        System.out.println("Invalid choice. Try again.");
            }
        }
    }
    private void chooseMeats(Scanner scanner, Sandwich sandwich) {
        String meatMenu = """
            
            --- Choose Your Meat ---
            Each meat: Small $1.00 / Medium $2.00 / Large $3.00
            Choose each type only once.
            
            1) Steak
            2) Ham
            3) Salami
            4) Roast Beef
            5) Chicken
            6) Bacon
            0) Done / No meat
            Enter your choice:
            """;

        while (true) {
            System.out.print(meatMenu);
            String choice = scanner.nextLine().trim();

            MeatType type;

            switch (choice) {
                case "1" -> type = MeatType.STEAK;
                case "2" -> type = MeatType.HAM;
                case "3" -> type = MeatType.SALAMI;
                case "4" -> type = MeatType.ROAST_BEEF;
                case "5" -> type = MeatType.CHICKEN;
                case "6" -> type = MeatType.BACON;
                case "0" -> {
                    return;
                }
                default -> {
                    System.out.println("Invalid choice. Try again.");
                    continue;
                }
            }

            boolean extra = chooseExtraMeat(scanner);
            sandwich.addMeat(new Meat(type, extra));

            System.out.println("\nCurrent sandwich:");
            System.out.println(sandwich.getDescription());
        }
    }

    private boolean chooseExtraCheese(Scanner scanner) {
        String portionMenu = """
            
            --- Would You Like an Extra Portion of Cheese? ---
            1) Yes
            2) No
            Enter your choice:
            """;

        while (true) {
            System.out.print(portionMenu);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    return true;
                }
                case "2" -> {
                    return false;
                }
                default ->
                        System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void chooseCheeses(Scanner scanner, Sandwich sandwich) {
        String cheeseMenu = """
            
            --- Choose Your Cheese ---
            Each cheese: Small $0.75 / Medium $1.50 / Large $2.25
            Choose each type only once.
            
            1) American
            2) Provolone
            3) Cheddar
            4) Swiss
            0) Done / No cheese
            Enter your choice:
            """;

        while (true) {
            System.out.print(cheeseMenu);
            String choice = scanner.nextLine().trim();

            CheeseType type;

            switch (choice) {
                case "1" -> type = CheeseType.AMERICAN;
                case "2" -> type = CheeseType.PROVOLONE;
                case "3" -> type = CheeseType.CHEDDAR;
                case "4" -> type = CheeseType.SWISS;
                case "0" -> {
                    return;
                }
                default -> {
                    System.out.println("Invalid choice. Try again.");
                    continue;
                }
            }

            boolean extra = chooseExtraCheese(scanner);
            sandwich.addCheese(new Cheese(type, extra));

            System.out.println("\nCurrent sandwich:");
            System.out.println(sandwich.getDescription());
        }
    }

    private void chooseRegularToppings(Scanner scanner, Sandwich sandwich) {
        String toppingMenu = """
            
            --- Choose Your Toppings ---
            All regular toppings are included.
            
            1) Lettuce
            2) Peppers
            3) Onions
            4) Tomatoes
            5) Jalapenos
            6) Cucumbers
            7) Pickles
            8) Guacamole
            9) Mushrooms
            0) Done / No toppings
            Enter your choice:
            """;

        while (true) {
            System.out.print(toppingMenu);
            String choice = scanner.nextLine().trim();

            RegularTopping topping;

            switch (choice) {
                case "1" -> topping = RegularTopping.LETTUCE;
                case "2" -> topping = RegularTopping.PEPPERS;
                case "3" -> topping = RegularTopping.ONIONS;
                case "4" -> topping = RegularTopping.TOMATOES;
                case "5" -> topping = RegularTopping.JALAPENOS;
                case "6" -> topping = RegularTopping.CUCUMBERS;
                case "7" -> topping = RegularTopping.PICKLES;
                case "8" -> topping = RegularTopping.GUACAMOLE;
                case "9" -> topping = RegularTopping.MUSHROOMS;
                case "0" -> {
                    return;
                }
                default -> {
                    System.out.println("Invalid choice. Try again.");
                    continue;
                }
            }

            sandwich.addRegularTopping(topping);

            System.out.println("\nCurrent sandwich:");
            System.out.println(sandwich.getDescription());
        }
    }

    private void chooseSauces(Scanner scanner, Sandwich sandwich) {
        String sauceMenu = """
            
            --- Choose Your Sauces ---
            All sauces are included.
            
            1) Mayo
            2) Mustard
            3) Ketchup
            4) Italian
            5) Thousand Island
            6) Vinaigrette
            0) Done / No sauce
            Enter your choice:
            """;

        while (true) {
            System.out.print(sauceMenu);
            String choice = scanner.nextLine().trim();

            SauceType sauce;

            switch (choice) {
                case "1" -> sauce = SauceType.MAYO;
                case "2" -> sauce = SauceType.MUSTARD;
                case "3" -> sauce = SauceType.KETCHUP;
                case "4" -> sauce = SauceType.ITALIAN;
                case "5" -> sauce = SauceType.THOUSAND_ISLAND;
                case "6" -> sauce = SauceType.VINAIGRETTE;
                case "0" -> {
                    return;
                }
                default -> {
                    System.out.println("Invalid choice. Try again.");
                    continue;
                }
            }

            sandwich.addSauce(sauce);

            System.out.println("\nCurrent sandwich:");
            System.out.println(sandwich.getDescription());
        }
    }

    private boolean chooseToasted(Scanner scanner) {
        String toastedMenu = """
            
            --- Would You Like Your Sandwich Toasted? ---
            1) Yes
            2) No
            Enter your choice:
            """;

        while (true) {
            System.out.print(toastedMenu);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    return true;
                }
                case "2" -> {
                    return false;
                }
                default ->
                        System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void addSandwich(Scanner scanner, Order currentOrder) {
        BreadType bread = chooseBread(scanner);
        Size size = chooseSize(scanner);

        Sandwich sandwich = new Sandwich(size, bread);

        chooseMeats(scanner, sandwich);
        chooseCheeses(scanner, sandwich);
        chooseRegularToppings(scanner, sandwich);
        chooseSauces(scanner, sandwich);

        boolean toasted = chooseToasted(scanner);
        sandwich.setToasted(toasted);


        currentOrder.addItem(sandwich);

        System.out.println("\nSandwich added to your order.");
    }

    private boolean checkout(Scanner scanner, Order currentOrder) {
        if (currentOrder.isEmpty()) {
            System.out.println("Your order is empty. Please add an item.");
            return false;
        }

        System.out.println("\n--- Checkout ---");
        System.out.print(currentOrder.getDescription());
        System.out.printf("%nTotal: $%.2f%n", currentOrder.getTotal());

        String checkoutMenu = """
            
            1) Confirm Order
            0) Cancel Order
            Enter your choice:
            """;

        while (true) {
            System.out.print(checkoutMenu);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    try {
                        ReceiptWriter receiptWriter = new ReceiptWriter();
                        Path receiptPath =
                                receiptWriter.saveReceipt(currentOrder);

                        System.out.println("Order confirmed!");
                        System.out.println("Receipt saved: " + receiptPath);
                        return true;
                    } catch (IOException e) {
                        System.out.println(
                                "Could not save receipt: " + e.getMessage()
                        );
                        System.out.println("Your order is still active.");
                        return false;
                    }
                }
                case "0" -> {
                    System.out.println("Order cancelled. Returning to Home Menu.");
                    return true;
                }
                default ->
                        System.out.println("Invalid choice. Try again.");
            }
        }
    }

}