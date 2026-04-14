# FinSafe Transaction Validator

FinSafe is a console-based digital wallet application built in Java. It provides a robust transaction processor that validates every "Spend" request against the user's current balance and maintains a history of recent transactions for auditing purposes.

## Key Features

1.  **Encapsulation**: Securely manages account data (`balance`, `accountHolder`) using private variables and controlled access methods.
2.  **Custom Exception Handling**: Uses a user-defined `InSufficientFundsException` to handle overdraft scenarios specifically.
3.  **Validation Logic**: 
    - Prevents negative transaction amounts (`IllegalArgumentException`).
    - Prevents spending beyond the available balance (`InSufficientFundsException`).
4.  **Transaction History**: Automatically tracks and displays the last 5 successful transactions in a mini-statement.

## Project Structure

The project consists of three core Java classes:

- **`Account.java`**: The main logic class that handles balance updates, validation, and history tracking.
- **`InSufficientFundsException.java`**: A custom exception class for handling overdraft errors.
- **`FinSafeApp.java`**: The entry point of the application, providing a text-based menu for user interaction.

## How to Run

Follow these steps to run the application on your local machine:

1.  **Open Terminal**: Navigate to the `src` directory containing the `.java` files.
2.  **Compile**: Run the following command to compile all files:
    ```bash
    javac *.java
    ```
3.  **Execute**: Run the main application class:
    ```bash
    java FinSafeApp
    ```

## Usage

Once launched, the application will prompt you for an account holder name. You can then choose from the following options:
- **1. Deposit**: Add funds to your account.
- **2. Withdraw**: Process a spend request (subject to validation).
- **3. View Mini Statement**: View your current balance and last 5 transactions.
- **4. Exit**: Close the application.
