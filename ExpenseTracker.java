import java.io.*;
import java.util.*;

public class ExpenseTracker {
    private static final String FILE_NAME = "expenses.txt";
    private static List<Expense> expenses = new ArrayList<>();

    public static void main(String[] args) {
        loadExpenses();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== Expense Tracker ====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Calculate Total");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    addExpense(sc);
                    break;
                case "2":
                    viewExpenses();
                    break;
                case "3":
                    calculateTotal();
                    break;
                case "4":
                    saveExpenses();
                    System.out.println("Exiting... Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void addExpense(Scanner sc) {
        try {
            System.out.print("Enter amount: ");
            double amount = Double.parseDouble(sc.nextLine());
            System.out.print("Enter category: ");
            String category = sc.nextLine();
            System.out.print("Enter description: ");
            String description = sc.nextLine();

            expenses.add(new Expense(amount, category, description));
            System.out.println("Expense added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Please enter a number.");
        }
    }

    private static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        System.out.println("\n--- All Expenses ---");
        for (Expense exp : expenses) {
            System.out.println(exp);
        }
    }

    private static void calculateTotal() {
        double total = 0;
        for (Expense exp : expenses) {
            total += exp.getAmount();
        }
        System.out.println("Total Expenses: " + total);
    }

    private static void saveExpenses() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Expense exp : expenses) {
                writer.write(exp.getAmount() + "," + exp.getCategory() + "," + exp.getDescription());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }

    private static void loadExpenses() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    double amount = Double.parseDouble(parts[0]);
                    String category = parts[1];
                    String description = parts[2];
                    expenses.add(new Expense(amount, category, description));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading expenses: " + e.getMessage());
        }
    }
}