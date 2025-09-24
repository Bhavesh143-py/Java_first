import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.io.IOException;

// import your custom InvalidInputException if it's not in the same package
// import your Transaction and FileHandler classes if needed
/**
* Manages the business logic for transactions: add, view, delete, reports, budget.
*/
public class TransactionManager {

private List<Transaction> transactions;
private double monthlyBudget = 0.0; // Default budget
private YearMonth currentMonth; // For budget checking

public TransactionManager() {
this.transactions = new ArrayList<>();
this.currentMonth = YearMonth.now();
loadTransactions();
}

/**
* Loads transactions from file.
*/
private void loadTransactions() {
try {
this.transactions = FileHandler.readTransactions();
System.out.println("Transactions loaded successfully.");
} catch (IOException e) {
System.err.println("Error loading transactions: " + e.getMessage());
this.transactions = new ArrayList<>();
}
}

/**
* Saves transactions to file.
*/
public void saveTransactions() {
try {
FileHandler.writeTransactions(transactions);

System.out.println("Transactions saved successfully.");
} catch (IOException e) {
System.err.println("Error saving transactions: " + e.getMessage());
}
}

/**
* Adds a new transaction.
*/
public void addTransaction(String type, double amount, String category, String dateStr, String
description) {
try {
Transaction t = new Transaction(type, amount, category, dateStr, description);
transactions.add(t);
saveTransactions();
System.out.println("Transaction added successfully.");
} catch (InvalidInputException e) {
System.err.println("Error adding transaction: " + e.getMessage());
}
}

/**
* Views all transactions.
*/
public void viewAllTransactions() {
if (transactions.isEmpty()) {
System.out.println("No transactions found.");
return;
}

System.out.println("\n--- All Transactions ---");
for (int i = 0; i < transactions.size(); i++) {
System.out.println((i + 1) + ". " + transactions.get(i));
}
System.out.println("------------------------");
}

/**
* Deletes a transaction by index.
*/
public void deleteTransaction(int index) {
if (index < 1 || index > transactions.size()) {
System.err.println("Invalid transaction index.");
return;
}
Transaction removed = transactions.remove(index - 1);
saveTransactions();
System.out.println("Transaction deleted: " + removed);
}

/**
* Generates a summary report.
*/
public void generateReport() {
if (transactions.isEmpty()) {
System.out.println("No transactions to report.");
return;
}

double totalExpenses = transactions.stream()
.filter(t -> t.getType().equals("EXPENSE"))
.mapToDouble(Transaction::getAmount)
.sum();
double totalIncome = transactions.stream()
.filter(t -> t.getType().equals("INCOME"))
.mapToDouble(Transaction::getAmount)
.sum();
double balance = totalIncome - totalExpenses;

System.out.println("\n--- Financial Summary ---");
System.out.printf("Total Expenses: $%.2f\n", totalExpenses);
System.out.printf("Total Income: $%.2f\n", totalIncome);
System.out.printf("Balance: $%.2f\n", balance);

// Expenses by category
Map<String, Double> categoryExpenses = transactions.stream()
.filter(t -> t.getType().equals("EXPENSE"))
.collect(Collectors.groupingBy(Transaction::getCategory,
Collectors.summingDouble(Transaction::getAmount)));
System.out.println("\nExpenses by Category:");
categoryExpenses.forEach((cat, amt) -> System.out.printf("%s: $%.2f\n", cat, amt));

// Budget check (for current month)
double currentMonthExpenses = transactions.stream()
.filter(t -> t.getDate().getYear() == currentMonth.getYear() &&
t.getDate().getMonth() == currentMonth.getMonth() &&
t.getType().equals("EXPENSE"))
.mapToDouble(Transaction::getAmount)

.sum();
System.out.printf("\nMonthly Budget: $%.2f\n", monthlyBudget);
System.out.printf("Current Month Expenses: $%.2f\n", currentMonthExpenses);
if (currentMonthExpenses > monthlyBudget) {
System.out.println("Warning: Over budget!");
} else {
System.out.println("Within budget.");
}
System.out.println("-------------------------");
}

/**
* Sets the monthly budget.
*/
public void setBudget(double budget) throws InvalidInputException {
if (budget < 0) {
throw new InvalidInputException("Budget cannot be negative.");
}
this.monthlyBudget = budget;
System.out.println("Budget set to $" + budget + " for the month.");
}

// Getters for menu
public double getMonthlyBudget() { return monthlyBudget; }
public List<Transaction> getTransactions() { return new ArrayList<>(transactions); } // Defensive copy
}