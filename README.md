# Bank Account System (Java OOP)

A menu-driven console bank application.

## Features
- Open savings or current accounts
- Deposit, withdraw, transfer and print statements
- Transaction history: date, type, amount, balance after
- Custom `InsufficientFundsException`
- Savings: minimum balance 500, 4% interest. Current: overdraft limit 5000

## OOP concepts
- **Encapsulation:** balance is private and changes only through methods
- **Inheritance and abstraction:** `SavingsAccount` and `CurrentAccount` extend abstract `Account`
- **Polymorphism:** each type defines its own lowest allowed balance

## Run (Java 17+)
    javac -d out src/main/java/bank/*.java
    java -cp out bank.Main

## Test (Maven)
    mvn test

Data is kept in memory, so it is cleared when the program exits.
