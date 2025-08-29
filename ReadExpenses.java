import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ReadExpenses {
    private static final File expenseFile = StoreExpenses.expenseFile;

    public static void readExpenses(){
        String expenseFileName = StoreExpenses.expenseFileName;
        try (BufferedReader reader = new BufferedReader(new FileReader(expenseFileName))){
            String line;
            while((line = reader.readLine()) != null)
                System.out.println(line);
        }catch (IOException e){
            System.out.println("Error reading expense file: " + e);
        }
    }

    public static void searchByCategory(String categoryToFind) {

        try (BufferedReader reader = new BufferedReader(new FileReader(expenseFile))) {
            String previousLine = null;
            String currentLine;
            boolean matchFound = false;

            while ((currentLine = reader.readLine()) != null) {
                if (currentLine.toLowerCase().contains("category: " + categoryToFind.toLowerCase())) {
                    matchFound = true;
                    System.out.println("Match found:");

                    if (previousLine != null) {
                        System.out.println(previousLine);
                    }

                    System.out.println(currentLine);

                    for (int i = 0; i < 2; i++) {
                        String nextLine = reader.readLine();
                        if (nextLine != null) System.out.println(nextLine);
                    }
                }

                previousLine = currentLine;
            }

            if (!matchFound) {
                System.out.println("No expenses found for category: " + categoryToFind);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

