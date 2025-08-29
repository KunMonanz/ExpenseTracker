import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Categories {
    private static final String categoriesFileName = "Categories.txt";
    private static final File categoriesFile = new File(categoriesFileName);

    public static void createCategoryFile() {
        try {
            if (!categoriesFile.exists()){
                categoriesFile.createNewFile();
                System.out.println("Categories file created!");
            }else
                System.out.println("Category file already exists");
        } catch (IOException e) {
            System.out.println("Error creating categories file: " + e);
        }
    }

    public static void addNewCategory(String newCategory){
        try {
            if (!categoriesFile.exists()){
                System.out.println("Categories file does not exist. Creating categories file...");
                categoriesFile.createNewFile();
                addNewCategoryLogic(newCategory.toLowerCase());
                System.out.println("Categories updated!");
            }else {
                addNewCategoryLogic(newCategory.toLowerCase());
                System.out.println("Categories updated!");
            }
        } catch (Exception e) {
            System.out.println("Error adding new category: " + e);
        }
    }

    public static List<String> categoriesList(){
        List<String> categories = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(categoriesFileName))){
            String line;
            while ((line = reader.readLine()) != null)
                categories.add(line);
        }catch (IOException e) {
            System.out.println("Error: " + e);
        }
        return categories;
    }

    public static void getCategories() {
        for (String category : categoriesList())
            System.out.println("- " + category);
    }

    private static void addNewCategoryLogic(String newCategory){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(categoriesFileName, true)) ){
            writer.write(newCategory);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
