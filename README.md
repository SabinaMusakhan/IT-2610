# OOP Assignment 1 — Smartphone / PhoneShop

CS 2155 Object-Oriented Programming (Java), Assignment 1, variant 9.

## What the program does

The program models a small phone shop.

- `Smartphone` is the main entity: brand, model, price, storage and availability.
  Every phone gets a unique ID from a static counter. Setters and constructors
  reject invalid values with `IllegalArgumentException`.
  Behaviour methods: `sell()`, `restock()`, `applyDiscount(percent)`.
- `PhoneShop` stores phones in an array of fixed capacity. It can add a phone,
  remove a phone by ID, find a phone by ID, calculate the average price, count
  available phones and print all phones. It handles the full and the empty array.
- `Main` demonstrates every feature without user input, including invalid
  value caught with `try/catch`.
- `SmartphoneTest` runs normal, boundary and invalid checks and prints PASS or
  FAIL for each one.

## How to run

In IntelliJ IDEA: open the project, then run `Main` or `SmartphoneTest`
with the green Run button.

From a terminal:

```
javac -d out src/*.java
java -cp out Main
java -cp out SmartphoneTest
```
