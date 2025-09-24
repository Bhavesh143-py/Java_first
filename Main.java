import java.util.Scanner;

/**
 * Main entry point for the Smart Expense Tracker application.
 * Provides a menu-driven console interface.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static TransactionManager manager = new TransactionManager();

    public static void main(String[] args) {
        System.out.println("Welcome to Smart Expense Tracker!");
        showMenu();
    }

    /**
     * Displays the main menu and handles user choices.
     */
    private static void showMenu() {
        int choice;
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Add Expense");
            System.out.println("2. Add Income");
            System.out.println("3. View All Transactions");
            System.out.println("4. Delete Transaction");
            System.out.println("5. Generate Report");

            System.out.println("6. Set Monthly Budget");
            System.out.println("7. Exit");
            System.out.print("Enter your choice (1-7): ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1:
                        addTransaction("EXPENSE");
                        break;
                    case 2:
                        addTransaction("INCOME");
                        break;
                    case 3:
                        manager.viewAllTransactions();
                        break;
                    case 4:
                        deleteTransaction();
                        break;
                    case 5:
                        manager.generateReport();
                        break;
                    case 6:
                        setBudget();
                        break;
                    case 7:
                        manager.saveTransactions(); // Final save
                        System.out.println("Goodbye!");
                        return;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        } while (true);
    }

    /**
     * Handles adding a transaction (expense or income).
     */
    private static void addTransaction(String type) {
        try {
            System.out.print("Enter amount: $");
            double amount = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Enter category (e.g., Food, Salary): ");
            String category = scanner.nextLine().trim();

            System.out.print("Enter date (yyyy-MM-dd): ");
            String dateStr = scanner.nextLine().trim();

            System.out.print("Enter description: ");
            String description = scanner.nextLine().trim();

            manager.addTransaction(type, amount, category, dateStr, description);
        } catch (NumberFormatException e) {
            System.err.println("Invalid amount. Please enter a valid number.");

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    /**
     * Handles deleting a transaction.
     */
    private static void deleteTransaction() {
        manager.viewAllTransactions();
        if (manager.getTransactions().isEmpty()) {
            return;
        }
        try {
            System.out.print("Enter transaction number to delete: ");
            int index = Integer.parseInt(scanner.nextLine().trim());
            manager.deleteTransaction(index);
        } catch (NumberFormatException e) {
            System.err.println("Invalid index. Please enter a number.");
        }
    }

    /**
     * Handles setting the budget.
     */
    private static void setBudget() {
        try {
            System.out.print("Enter monthly budget: $");
            double budget = Double.parseDouble(scanner.nextLine().trim());

            manager.setBudget(budget);
        } catch (NumberFormatException e) {
            System.err.println("Invalid budget. Please enter a valid number.");
        } catch (InvalidInputException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}