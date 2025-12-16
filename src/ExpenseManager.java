import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseManager {
    private List<Expense> expenses;

    public ExpenseManager() {
        expenses = new ArrayList<>();
    }

    public void addExpense(double amount, String category, LocalDate date) {
        expenses.add(new Expense(amount, category, date));
    }

    public List<Expense> getAllExpenses() {
        return expenses;
    }

    public double getMonthlyTotal(int year, int month) {
        return expenses.stream()
                .filter(e -> e.getDate().getYear() == year && e.getDate().getMonthValue() == month)
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    public void printReport() {
        System.out.println("\n======= Expense Report =======");
        for (Expense e : expenses) {
            System.out.println(e);
        }
        System.out.println("Total expenses recorded: " + expenses.size());
    }
}
