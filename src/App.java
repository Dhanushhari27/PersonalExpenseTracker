import java.time.LocalDate;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        ExpenseManager manager = new ExpenseManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== Personal Expense Tracker ====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. View Monthly Total");
            System.out.println("4. Generate Report");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Enter category (FOOD, TRANSPORT, BILLS, ENTERTAINMENT, SHOPPING, OTHER): ");
                    String category = scanner.nextLine().toUpperCase();

                    System.out.print("Enter date (YYYY-MM-DD): ");
                    String dateInput = scanner.nextLine();
                    LocalDate date = LocalDate.parse(dateInput);

                    manager.addExpense(amount, category, date);
                    System.out.println("Expense added successfully!");
                    break;

                case 2:
                    System.out.println("\n=== All Expenses ===");
                    for (Expense e : manager.getAllExpenses()) {
                        System.out.println(e);
                    }
                    break;

                case 3:
                    System.out.print("Enter year: ");
                    int year = scanner.nextInt();
                    System.out.print("Enter month (1-12): ");
                    int month = scanner.nextInt();
                    double total = manager.getMonthlyTotal(year, month);
                    System.out.println("Total for " + year + "-" + month + ": $" + total);
                    break;

                case 4:
                    manager.printReport();
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
