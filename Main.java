package exception;
import java.util.Scanner;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static double balance = 5000;

    // Deposit money
    static void deposit(double amount) {

        if (amount <= 0) {
            throw new InvalidAmountException(
                "Deposit amount must be greater than zero"
            );
        }

        balance = balance + amount;

        System.out.println("Deposit successful!");
        System.out.println("New balance: " + balance);
    }

    // Withdraw money
    static void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                "Withdrawal amount must be greater than zero"
            );
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient account balance"
            );
        }

        balance = balance - amount;

        System.out.println("Withdrawal successful!");
        System.out.println("Remaining balance: " + balance);
    }

    // Exception propagation demonstration
    static void processWithdrawal(double amount)
            throws InsufficientBalanceException {

        withdraw(amount);
    }

    // File handling demonstration
    static void readFile() {

        try (FileReader file = new FileReader("account.txt")) {

            System.out.println("File opened successfully!");

        }
        catch (IOException e) {

            System.out.println("File error: " + e.getMessage());

        }
    }

    // Arithmetic exception demonstration
    static void divideMoney() {

        try {

            System.out.print("Enter divisor: ");
            int number = Integer.parseInt(sc.nextLine());

            int result = 100 / number;

            System.out.println("Result: " + result);

        }
        catch (ArithmeticException e) {

            System.out.println("Cannot divide by zero!");

        }
        catch (NumberFormatException e) {

            System.out.println("Please enter a valid number!");

        }
        finally {

            System.out.println("Division operation completed.");

        }
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Read Account File");
            System.out.println("5. Divide Money");
            System.out.println("6. Exit");

            try {

                System.out.print("Enter your choice: ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:

                        System.out.print("Enter deposit amount: ");

                        double depositAmount =
                            Double.parseDouble(sc.nextLine());

                        try {
                            deposit(depositAmount);
                        }
                        catch (InvalidAmountException e) {
                            System.out.println(e.getMessage());
                        }
                        finally {
                            System.out.println("Deposit operation finished.");
                        }

                        break;

                    case 2:

                        System.out.print("Enter withdrawal amount: ");

                        double withdrawAmount =
                            Double.parseDouble(sc.nextLine());

                        try {

                            processWithdrawal(withdrawAmount);

                        }
                        catch (InsufficientBalanceException e) {

                            System.out.println(e.getMessage());

                        }
                        catch (InvalidAmountException e) {

                            System.out.println(e.getMessage());

                        }
                        finally {

                            System.out.println("Withdrawal operation finished.");

                        }

                        break;

                    case 3:

                        System.out.println("Current balance: " + balance);
                        break;

                    case 4:

                        readFile();
                        break;

                    case 5:

                        divideMoney();
                        break;

                    case 6:

                        System.out.println("Thank you for using our bank!");
                        sc.close();
                        return;

                    default:

                        System.out.println("Invalid menu choice!");
                }

            }
            catch (NumberFormatException e) {

                System.out.println("Please enter a valid numeric input!");

            }
        }
    }
}