# The Deli

A Java console application for creating deli orders with custom sandwiches, drinks, and chips.

Developed for Java Academy Capstone 2.

## Features

- Customize sandwiches in three sizes: 4", 8", and 12".
- Choose white, wheat, rye, or wrap bread.
- Add meats, cheeses, regular toppings, and sauces.
- Request extra meat or cheese for an additional charge.
- Choose whether each sandwich is toasted.
- Prevent duplicate ingredient types within a sandwich.
- Add drinks by size and flavor, and choose from three chip varieties.
- Review item details, prices, and the order total.
- Confirm or cancel an order.
- Save confirmed orders as text receipts.

Regular toppings, sauces, and toasting are included at no additional charge.

Orders may contain multiple sandwiches or only drinks and chips. Each sandwich is customized separately. Empty orders cannot proceed to checkout.

## Technologies

- Java 17
- Maven
- IntelliJ IDEA
- Git and GitHub

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/aidanau8/capstone-2.git
   ```

2. Open the project in IntelliJ IDEA.
3. Select JDK 17 and allow Maven to load.
4. Run `Main.java` in `src/main/java/com/pluralsight`.
5. Follow the numbered console menus.

Use the project root as the working directory.

## Application Structure

| Component | Responsibility |
|---|---|
| `Main` | Starts the application. |
| `UserInterface` | Displays menus and handles user input. |
| `Order` | Stores items and calculates the order total. |
| `OrderItem` | Defines the shared price and description methods. |
| `Sandwich` | Stores ingredients and calculates the sandwich price. |
| `Meat` and `Cheese` | Calculate prices based on size and extra portions. |
| `Drink` and `Chip` | Represent drinks and chips with their prices and descriptions. |
| `ReceiptWriter` | Saves confirmed orders to text files. |
| `enums` | Defines the available selection values. |

`Sandwich`, `Drink`, and `Chip` implement `OrderItem`. This allows `Order` to store different products in one `ArrayList<OrderItem>`.

## Receipts

The application automatically creates a `receipts` folder when needed.

Each confirmed order is saved in a separate file using this filename format:

```text
yyyyMMdd-HHmmss.txt
```

Receipts contain the date and time, item descriptions, individual prices, and the total. Cancelled orders do not create receipts.

## Manual Testing

The application was checked manually for:

- Adding sandwiches, drinks, and chips.
- Small sandwich pricing with regular and extra portions.
- Duplicate meat prevention.
- Free regular toppings, sauces, and toasting.
- Invalid input in sandwich selection menus.
- Checkout with an empty order.
- Order confirmation and saved receipt contents.
- Cancellation from the Order Menu and Checkout.
- Starting an empty order after cancellation.
- Calculating the total for a sandwich and chips.

## UML Class Diagram

![UML class diagram](images/uml-diagram.png)

## Screenshots

### Current Order

![Current order](images/order-menu.png)

### Checkout

![Checkout](images/checkout.png)

### Saved Receipt

![Saved receipt](images/receipt.png)

## Author

Aidana Usonbekova
