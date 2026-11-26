# ECommerceSystem

ECommerceSystem is a small Java console application that simulates a basic online shopping system. It allows a customer to browse products, manage a shopping cart, place orders and simulate changes to their order status.

## Project background

I originally created this project as part of a university assignment focused on Java and object-oriented programming (OOP). I later revisited it to improve the original implementation and make it a more complete learning project.

The goal of this updated version is to keep the original idea while improving the way data is handled, adding a more flexible shopping menu and introducing automated tests. I decided to keep it as a console application so that the focus remains on Java fundamentals rather than web development or interface design.

## Features

- Browse a predefined catalog of products with unique IDs and prices.
- Enter a customer name and manage a shopping cart.
- Add or remove products using their IDs, including repeated products.
- Calculate cart totals using `BigDecimal`.
- Confirm or cancel checkout before placing an order.
- View multiple orders created during the same session.
- Simulate shipping, delivery and cancellation using predefined order statuses.
- Handle invalid menu choices, product IDs and empty carts.
- Exit normally when console input ends.

## Technologies used

| Technology | Purpose |
| --- | --- |
| Java 17+ | Main programming language |
| Java Collections (`List`, `ArrayList`) | Shopping cart and order history |
| `BigDecimal` | Exact decimal calculations for prices and totals |
| Maven | Build and dependency management |
| JUnit 5 | Automated testing |

The application itself uses only the Java standard library. JUnit is used for testing.

## Project structure

```text
ECommerceSystem/
├── src/
│   ├── main/java/com/ecommerce/
│   │   ├── ECommerceApp.java
│   │   ├── Product.java
│   │   ├── Customer.java
│   │   └── orders/
│   │       ├── Order.java
│   │       └── OrderStatus.java
│   └── test/java/com/ecommerce/
│       ├── ECommerceAppTest.java
│       ├── ProductTest.java
│       ├── CustomerTest.java
│       └── orders/
│           └── OrderTest.java
├── checks/
│   └── SmokeChecks.java
├── screenshots/
├── .gitignore
├── pom.xml
├── TEST-RESULTS.txt
└── README.md
```

The main classes have separate responsibilities:

- `ECommerceApp` runs the console menu and handles user input.
- `Product` represents a product and validates its ID, name and price.
- `Customer` stores customer information and manages the shopping cart.
- `Order` stores purchased products, calculates the order total and manages status changes.
- `OrderStatus` defines the possible order statuses using a Java enum.

## Getting started

### Requirements

- JDK 17 or later
- Apache Maven
- A terminal or Java IDE, such as IntelliJ IDEA

Check that Java and Maven are installed:

```bash
java -version
mvn -version
```

Download or clone this repository, then open a terminal in the project directory containing `pom.xml`.

### Build and run

Compile the application and run its tests:

```bash
mvn test
```

Start the application:

```bash
java -cp target/classes com.ecommerce.ECommerceApp
```

You can also open the project in IntelliJ IDEA as a Maven project and run the `main()` method in `ECommerceApp.java`.

## How to use the application

Enter a customer name at startup and select an option from the menu:

```text
1. View catalog
2. Add product
3. Remove product
4. View cart
5. Checkout
6. View orders
7. Simulate order status update
0. Exit
```

The sample catalog contains three products:

| ID | Product | Price |
| --- | --- | ---: |
| 101 | Mouse | $19.99 |
| 102 | Keyboard | $49.99 |
| 103 | Screen | $129.99 |

For example, add a Mouse and a Keyboard using option `2` and their product IDs. Select option `4` to view the cart. The total should be `$69.98`. Select option `5` and enter `y` to place the order. You can then view it with option `6` or simulate a status update with option `7`.

The order lifecycle follows these simplified rules:

```text
PLACED -> SHIPPED -> DELIVERED
   |
   +----> CANCELLED
```

An order can only be cancelled before shipping. Delivered and cancelled orders cannot change status again. These rules are specific to this simulation.

## Screenshots

The following screenshots were taken while running the application and its tests locally.

### Main menu

![Application welcome message and main menu](screenshots/01-main-menu.png)

### Product catalog

![Catalog showing product IDs, names and prices](screenshots/02-product-catalog.png)

### Shopping cart

![Shopping cart containing three products with a total of $199.97](screenshots/03-shopping-cart.png)

### Checkout and order summary

![Confirmed order with a total of $69.98 and PLACED status](screenshots/04-order-summary.png)

### Order status update

![Order successfully updated to SHIPPED](screenshots/05-order-status.png)

### Automated tests

![Maven build success with 10 passing JUnit tests](screenshots/06-unit-tests.png)

### Input validation

![Application rejecting product removal and checkout from an empty cart](screenshots/07-input-validation.png)

## Improvements from the original version

The original assignment already had separate classes for products, customers and orders. I kept that structure and focused on improving the existing logic instead of rebuilding the entire application.

| Original version | Updated version |
| --- | --- |
| Fixed-size array for the shopping cart | `ArrayList` with the original 20-item limit |
| `double` for prices | `BigDecimal` for decimal calculations |
| Products could be modified after purchase | Immutable products and read-only order snapshots |
| Fixed shopping sequence | Interactive menu with multiple orders per session |
| Order statuses stored as strings | `OrderStatus` enum and controlled transitions |
| Input loop could continue indefinitely when input ended | Graceful end-of-input handling |
| Limited validation | Validation of object data and user input |
| No automated test suite | Maven and JUnit tests |

One important change was replacing `double` with `BigDecimal`. Floating-point numbers can introduce small precision errors, which makes them less suitable for monetary calculations. The updated version also rejects prices with fractions of a cent rather than silently rounding them.

Another issue was that the original order could reference mutable product objects. If a product price changed later, the displayed order details could become inconsistent with the stored total. Making products immutable and copying the order's product list helps preserve the original purchase information.

## Testing

Run the automated tests with:

```bash
mvn test
```

The JUnit suite covers product validation, shopping cart operations, order management and console behavior.

On November 26, 2026, I ran the tests locally on Windows and obtained the following results:

| Test class | Tests passed |
| --- | ---: |
| `CustomerTest` | 3 |
| `ECommerceAppTest` | 2 |
| `OrderTest` | 3 |
| `ProductTest` | 2 |
| **Total** | **10** |

```text
Tests run: 10, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

An additional standalone Java check runner is included in `checks/SmokeChecks.java`. The recorded review results in `TEST-RESULTS.txt` show 23 successful checks. These overlap with some of the JUnit tests and are not a measure of code coverage.

After running `mvn test`, the standalone checks can also be run from the project root using:

```bash
javac --release 17 -cp target/classes -d target/test-classes checks/SmokeChecks.java
```

On Windows PowerShell:

```powershell
java -cp "target/classes;target/test-classes" SmokeChecks
```

On Linux or macOS:

```bash
java -cp "target/classes:target/test-classes" SmokeChecks
```

I also tested the main shopping workflow manually, including adding products, displaying the cart, confirming an order, updating its status and attempting checkout with an empty cart.

## Learning objectives

This project is part of my Computer Science portfolio and is intended to help me build a stronger foundation in Java. In particular, it covers:

- Object-oriented programming, including classes, constructors, encapsulation and object composition.
- Arrays, collections, loops and conditional statements.
- Input validation and exception handling.
- Immutability and defensive copying to protect application data.
- Modeling simple business rules using enums.
- Automated testing and managing a Java project with Maven.

Revisiting an earlier assignment also provides an opportunity to compare an introductory implementation with a more reliable version without losing the original learning objectives.

## Current limitations

This is an educational simulation rather than a real e-commerce platform.

- All cart and order data is stored in memory and is lost when the application closes.
- The product catalog and prices are predefined.
- There is no inventory management or database.
- Repeated products are stored as separate cart entries rather than quantity-based order items.
- Only one customer is managed per session.
- There is no authentication, payment processing or real delivery tracking.
- The interface is console-based.

## Acknowledgments and licensing

This project originated as a university assignment and was later modernized as a learning exercise. 
