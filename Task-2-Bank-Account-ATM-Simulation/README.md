# Bank Account & ATM Simulation Engine

## Project Overview

The Bank Account & ATM Simulation Engine is a Java-based console application that simulates basic banking operations. It allows customers to access savings and checking accounts, perform deposits and withdrawals, calculate savings interest, and view transaction history through an interactive ATM menu.

The project demonstrates Object-Oriented Programming (OOP) concepts, inheritance, polymorphism, abstraction, encapsulation, and custom exception handling.

## Features

- Customer profile management.
- Four-digit ATM PIN verification.
- Savings account management.
- Checking account management.
- Money deposits and withdrawals.
- Savings account interest calculation.
- Checking account overdraft facility.
- Custom exception handling.
- Transaction history with date and time.
- Balance display and account details.

## Technologies Used

- Java (JDK 17 or above)
- Visual Studio Code
- Java Collections Framework
- Java Time API

## Object-Oriented Programming Concepts

1. **Abstraction:** The `Account` class is implemented as an abstract class.
2. **Inheritance:** `SavingsAccount` and `CheckingAccount` inherit from `Account`.
3. **Polymorphism:** Both account classes implement their own withdrawal methods.
4. **Encapsulation:** Customer and transaction details use private fields and getter methods.
5. **Exception Handling:** Custom exceptions handle insufficient funds and invalid PIN entries.

## Project Structure

```text
BankAccountATMSimulation/
│
└── src/
    ├── Account.java
    ├── Customer.java
    ├── SavingsAccount.java
    ├── CheckingAccount.java
    ├── ATM.java
    ├── InsufficientFundsException.java
    ├── InvalidPINException.java
    ├── Transaction.java
    └── TransactionLog.java
```

## Demonstration Details

| Parameter | Value |
|---|---:|
| Customer Name | Siddhi |
| Customer ID | C001 |
| Demonstration PIN | 1234 |
| Savings Account Balance | ₹10,000 |
| Checking Account Balance | ₹5,000 |
| Savings Interest Rate | 4% |
| Checking Overdraft Limit | ₹5,000 |

*These are demonstration values used for the application.*

## How to Run the Project

**Prerequisites:** Install JDK 17 or above and configure Java in your system PATH.

1. Clone or download this repository.
2. Open the project folder in Visual Studio Code.
3. Open the terminal.
4. Navigate to the source folder:

```bash
cd src
```

5. Compile the Java files:

```bash
javac *.java
```

6. Run the application:

```bash
java ATM
```

7. Enter the demonstration PIN `1234` to access the ATM menu.

## Exception Handling

The application implements two custom exceptions:

- `InsufficientFundsException`: Handles withdrawals that exceed the permitted balance and overdraft limit.
- `InvalidPINException`: Handles incorrect ATM PIN entries.

## Transaction Management

Transactions are maintained using an `ArrayList`. Each transaction records its type, amount, resulting account balance, and timestamp.

## Project Limitations

- This is an educational console-based simulation.
- Account and transaction data are stored in memory and are not permanently saved.
- The demonstration PIN is hardcoded.
- The application does not connect to a real banking system.

## Conclusion

This project demonstrates the practical implementation of Java Object-Oriented Programming concepts through a banking simulation. It provides experience in class design, inheritance, polymorphism, custom exceptions, collections, and transaction management.

**Project:** Bank Account & ATM Simulation Engine  
**Internship:** Datheon Java Programming Internship
