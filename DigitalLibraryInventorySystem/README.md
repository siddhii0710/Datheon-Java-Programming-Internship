# Digital Library Inventory & Checkout Management System

## Project Overview

The Digital Library Inventory & Checkout Management System is a Java-based application designed to manage library book inventory, member registration, book checkout, book returns, and overdue fine calculations.

The system uses a CSV dataset to load book information and provides a menu-driven interface for managing library operations.

## Features

- Load book records from a CSV dataset.
- Display all books in the library catalog.
- Search books by title, author, and availability.
- Register library members.
- Checkout books and generate due dates.
- Return borrowed books.
- Calculate overdue fines automatically.
- Track member borrowing records.

## Technologies Used

- Java (JDK 17+)
- Java Collections Framework
- HashMap
- LocalDate API
- CSV File Handling

## Project Structure

```text
DigitalLibraryInventorySystem/
│
├── src/
│   ├── Book.java
│   ├── Member.java
│   └── LibrarySystem.java
│
├── books_catalog.csv
└── README.md
```

## Library Rules

- Loan period: 14 days.
- Overdue fine: ₹5 per day.
- Book availability is updated during checkout and return.

## How to Run

1. Install JDK 17 or later.
2. Clone or download this repository.
3. Open the project folder in VS Code.
4. Open the terminal in the project folder.
5. Compile the Java files:

```bash
javac -d src src/*.java
```

6. Run the application:

```bash
java -cp src LibrarySystem
```

Ensure that `books_catalog.csv` is present in the main project folder.

## Author

Siddhi Panchal
