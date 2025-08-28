import java.io.*;
import java.util.*;
import java.util.function.Predicate;

public class ExpenseManager {
    private static final File expenseFile = StoreExpenses.expenseFile;

    public static void searchByCategory(String categoryToFind) {
        searchLines(
                line -> line.toLowerCase().contains("category: " + categoryToFind.toLowerCase()),
                true, 2,
                "category", categoryToFind
        );
    }

    public static void searchByDescription(String descriptionToFind) {
        searchLines(
                line -> line.toLowerCase().contains("description: " + descriptionToFind.toLowerCase()),
                false, 3,
                "description", descriptionToFind
        );
    }

    private static void searchLines(Predicate<String> matchCondition,
                                    boolean includePrevious,
                                    int linesAfter,
                                    String label,
                                    String valueToFind) {
        try (BufferedReader reader = new BufferedReader(new FileReader(expenseFile))) {
            String previousLine = null;
            String currentLine;
            boolean matchFound = false;

            while ((currentLine = reader.readLine()) != null) {
                if (matchCondition.test(currentLine)) {
                    matchFound = true;
                    System.out.println("Match found for " + label + ": " + valueToFind);

                    if (includePrevious && previousLine != null) {
                        System.out.println(previousLine);
                    }

                    System.out.println(currentLine);

                    for (int i = 0; i < linesAfter; i++) {
                        String nextLine = reader.readLine();
                        if (nextLine != null) System.out.println(nextLine);
                    }

                    System.out.println("-----------------------------");
                }

                previousLine = currentLine;
            }

            if (!matchFound) {
                System.out.println("No expenses found for " + label + ": " + valueToFind);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
