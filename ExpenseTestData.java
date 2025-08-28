import java.util.ArrayList;
import java.util.List;

public class ExpenseTestData {
    public static void main(String[] args) {
        List<Expenses> testExpenses = new ArrayList<>();

        testExpenses.add(new Expenses(4500, "Weekend hiking trip", "recreation"));
        testExpenses.add(new Expenses(1200, "Board game purchase", "recreation"));
        testExpenses.add(new Expenses(3000, "Swimming pool pass", "recreation"));

        testExpenses.add(new Expenses(2500, "Lunch at local café", "feeding"));
        testExpenses.add(new Expenses(800, "Groceries - fruits and snacks", "feeding"));
        testExpenses.add(new Expenses(1500, "Dinner takeout", "feeding"));

        testExpenses.add(new Expenses(1000, "Bus fare to work", "transport"));
        testExpenses.add(new Expenses(3500, "Fuel refill", "transport"));
        testExpenses.add(new Expenses(600, "Bike maintenance", "transport"));

        testExpenses.add(new Expenses(5000, "Electricity bill", "utilities"));
        testExpenses.add(new Expenses(2500, "Water bill", "utilities"));
        testExpenses.add(new Expenses(1500, "Mobile data recharge", "utilities"));

        testExpenses.add(new Expenses(2000, "Movie night ticket", "entertainment"));
        testExpenses.add(new Expenses(1000, "Music streaming subscription", "entertainment"));
        testExpenses.add(new Expenses(1800, "Online gaming credits", "entertainment"));

        for (Expenses expense : testExpenses) {
            StoreExpenses.addNewExpense(expense);
        }

        System.out.println("Test expenses added successfully.");
    }
}
