import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class StoreExpenses {
    public static final String expenseFileName = "Expenses.txt";
    public static final File expenseFile = new File(expenseFileName);
    private static String expenseAddedRemark = "Expense add!";

    public static void addNewExpense(Expenses expenses) {
        try {
            if (!expenseFile.exists()) {
                System.out.println("File does not exist. Creating file...");
                expenseFile.createNewFile();
                addNewExpenseLogic(expenses);
                System.out.println(expenseAddedRemark);
            }
            addNewExpenseLogic(expenses);
            System.out.println(expenseAddedRemark);
        } catch (IOException e) {
            System.out.println("Error adding new expense: " + e);;
        }
    }

    public static void createExpenseFile(){
        try {
            if (!expenseFile.exists()) {
                expenseFile.createNewFile();
                System.out.println("File created");
            }
            else
                System.out.println("File already exists");
        } catch (IOException e) {
            System.out.println("Error creating file : " + e);;
        }
    }

    private static void addNewExpenseLogic(Expenses expenses) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(expenseFileName, true))) {
            writer.write("Description: " + expenses.getDescription());
            writer.newLine();
            writer.write("Category: " + expenses.getCategory());
            writer.newLine();
            writer.write("Amount: " + expenses.getAmount());
            writer.newLine();
            writer.write("-----------------------------");
            writer.newLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
