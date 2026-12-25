# Personal Expense Tracker

A beginner-friendly, console-based expense tracker built in Java. The project is being developed step by step to practise object-oriented programming, collections, methods, input handling, and eventually file handling and GUI development.

## Project Status

**Current milestone: Phase 1 — Core console functionality**

The application can record income and expenses during a program run, display the transaction history, and calculate the current balance. Data is currently stored in memory, so it is not retained after the application exits.

## Features Implemented

- **Add Income:** Enter an amount, category, and description. The transaction type is set to `Income` automatically.
- **Add Expense:** Enter an amount, category, and description. The transaction type is set to `Expense` automatically.
- **View Transactions:** Display the recorded transactions with their amount, type, category, and description.
- **View Balance:** Calculate the balance using total income minus total expenses.
- **Menu-driven interaction:** Use a console menu to choose an operation and continue until choosing Exit.

## How It Was Built

The project is split into three classes, with each class having a focused responsibility.

| File | Responsibility |
|---|---|
| `Main.java` | Displays the menu, accepts user input, creates transaction objects, and calls the tracker methods. |
| `Transaction.java` | Represents one income or expense transaction and stores its details. |
| `ExpenseTracker.java` | Stores transactions and provides methods to add, display, and calculate transaction totals. |

### 1. Transaction class

A `Transaction` object contains four fields:

- `amount` — transaction value (`double`)
- `type` — `Income` or `Expense`
- `category` — for example, Salary, Food, or Shopping
- `description` — a short explanation of the transaction

The fields are private. Constructors initialise objects, while getters and setters provide controlled access to their values. This practises **encapsulation**.

### 2. ExpenseTracker class

An `ArrayList<Transaction>` stores the transaction objects. The class currently provides these methods:

- `addTransaction(Transaction transaction)` — adds one transaction to the list.
- `viewTransactions()` — loops through the list and displays each transaction.
- `calculateTotalIncome()` — adds the amounts of transactions whose type is `Income`.
- `calculateTotalExpense()` — adds the amounts of transactions whose type is `Expense`.
- `calculateBalance()` — returns total income minus total expenses.

The total calculations reuse loops, conditions, getters, and the transaction list. The balance method reuses the two total-calculation methods instead of repeating their logic.

### 3. Main class

The main method creates an `ExpenseTracker` object and runs a menu in a `while` loop. A `switch` statement handles the user's selection. For income and expense, the program collects the amount, category, and description, creates a `Transaction` object, and sends it to `addTransaction()`.

The Scanner uses `nextDouble()` for the amount and then consumes the remaining newline before reading category and description with `nextLine()`. This allows text containing spaces to be entered.

## Why This Structure?

The classes separate the work of the application:

- `Transaction` models one record.
- `ExpenseTracker` manages records and business logic.
- `Main` handles the menu and user interaction.

This separation makes the code easier to understand, test, maintain, and extend. It also gives practical experience with classes, objects, constructors, encapsulation, instance variables, methods, and object interaction.

## Tech Stack

- **Language:** Java
- **Collections:** Java Collections Framework — `ArrayList`
- **Input:** `Scanner`
- **Interface:** Command-line / console
- **Version control:** Git and GitHub

No external libraries or database are currently required.

## How to Run

Make sure a JDK is installed. From the repository's root directory, compile the source files:

```bash
javac src/*.java
```

Run the application:

```bash
java -cp src Main
```

## Current Limitations

- Transactions are stored only in an in-memory `ArrayList`; they disappear when the program exits.
- Input validation and error handling still need improvement.
- Search, filtering, editing, and deleting transactions are not implemented yet.
- The interface is currently console-based.

## Upcoming Development Roadmap

The next improvements are planned in stages. The order may change as the project develops.

### Phase 2 — Improve transaction management

- Validate amounts and reject invalid values.
- Improve handling of invalid menu input.
- Search transactions by category or description.
- Filter transactions by type (income or expense).
- Sort transactions by amount or other useful fields.
- Update and delete existing transactions.
- Improve the formatting of transaction history and balance output.

### Phase 3 — Save data permanently

- Learn Java file handling.
- Save transactions to a CSV or text file.
- Load saved transactions when the application starts.
- Make sure new changes are retained between program runs.

### Phase 4 — Build a graphical interface

- Explore Java Swing.
- Create forms to add income and expenses.
- Display transactions in a table.
- Add a dashboard showing income, expenses, and balance.
- Explore charts to visualise spending.

## Learning Goals

This project is also a practical learning exercise. The aim is to understand each feature and be able to explain why it was implemented, how the code works, and how the classes interact—not just to make the program run.

---

*This README describes the features implemented so far and the planned direction of the project. It will be updated as development continues.*
