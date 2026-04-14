import java.util.Scanner;

public class FinSafeApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to FinSafe Digital Wallet");
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine();

        Account myAccount = new Account(name, 0.0);

        boolean exit = false;
        while (!exit) {
            System.out.println("\nOptions:");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw (Process Transaction)");
            System.out.println("3. View Mini Statement");
            System.out.println("4. Exit");
            System.out.print("Choose an option character: ");

            String choice = scanner.next();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter deposit amount: ");
                        double depAmt = scanner.nextDouble();
                        myAccount.deposit(depAmt);
                        break;

                    case "2":
                        System.out.print("Enter withdrawal amount: ");
                        double wthAmt = scanner.nextDouble();
                        myAccount.processTransaction(wthAmt);
                        break;

                    case "3":
                        myAccount.printMiniStatement();
                        break;

                    case "4":
                        exit = true;
                        System.out.println("Thank you for using FinSafe!");
                        break;

                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (InSufficientFundsException e) {
                System.out.println("FAILED: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("ERROR: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}
