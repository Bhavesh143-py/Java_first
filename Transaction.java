import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
* Represents a single financial transaction (expense or income).
*/
public class Transaction {
private String type; // "EXPENSE" or "INCOME"
private double amount;
private String category;
private LocalDate date;
private String description;

// Constructor
public Transaction(String type, double amount, String category, String dateStr, String description)
throws InvalidInputException {

if (amount < 0) {
throw new InvalidInputException("Amount cannot be negative.");
}
if (!type.equals("EXPENSE") && !type.equals("INCOME")) {
throw new InvalidInputException("Type must be EXPENSE or INCOME.");
}
try {
this.date = LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE);
} catch (DateTimeParseException e) {
throw new InvalidInputException("Invalid date format. Use yyyy-MM-dd (e.g., 2023-10-15).");
}
this.type = type;
this.amount = amount;
this.category = category;
this.description = description;
}

// Getters
public String getType() { return type; }
public double getAmount() { return amount; }
public String getCategory() { return category; }
public LocalDate getDate() { return date; }
public String getDescription() { return description; }

// toString for display
@Override
public String toString() {
return String.format("%s | Amount: $%.2f | Category: %s | Date: %s | Desc: %s",
type, amount, category, date.toString(), description);

}

// CSV format string for file storage
public String toCSV() {
return String.format("%s,%.2f,%s,%s,%s", type, amount, category, date.toString(), description);
}

// Factory method to parse from CSV line
public static Transaction fromCSV(String line) throws InvalidInputException {
String[] parts = line.split(",", 5); // Limit to 5 to handle descriptions with commas
if (parts.length != 5) {
throw new InvalidInputException("Invalid CSV format.");
}
return new Transaction(parts[0], Double.parseDouble(parts[1]), parts[2], parts[3], parts[4]);
}
}