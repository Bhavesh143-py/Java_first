import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
* Handles reading and writing transactions to/from a CSV file.
*/
public class FileHandler {
private static final String FILE_NAME = "transactions.csv";

/**

* Writes the list of transactions to the CSV file.
*/
public static void writeTransactions(List<Transaction> transactions) throws IOException {
try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
// Write header
writer.println("Type,Amount,Category,Date,Description");
// Write transactions
for (Transaction t : transactions) {
writer.println(t.toCSV());
}
} catch (IOException e) {
throw new IOException("Error writing to file: " + e.getMessage());
}
}

/**
* Reads transactions from the CSV file.
*/
public static List<Transaction> readTransactions() throws IOException {
List<Transaction> transactions = new ArrayList<>();
File file = new File(FILE_NAME);
if (!file.exists()) {
return transactions; // Empty list if file doesn't exist
}

try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
// Skip header
reader.readLine();
String line;

while ((line = reader.readLine()) != null) {
if (!line.trim().isEmpty()) {
try {
Transaction t = Transaction.fromCSV(line);
transactions.add(t);
} catch (InvalidInputException e) {
System.err.println("Skipping invalid transaction: " + line + " (Error: " + e.getMessage() +
")");
}
}
}
} catch (IOException e) {
throw new IOException("Error reading from file: " + e.getMessage());
}
return transactions;
}
}