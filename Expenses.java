import java.util.List;

public class Expenses {
    private static final List<String> categories = Categories.categoriesList();
    private double amount;
    private String description;
    private String category;

    public Expenses(double amount, String description, String category) {
        setAmount(amount);
        setCategory(category);
        setDescription(description);
    }

    public static void addCategory(String newCategory){
        categories.add(newCategory.toLowerCase());
    }

    @Override
    public String toString() {
        return "Description: " + description + "\n" +
                "Category: " + category + "\n" +
                "Amount: " + amount + "\n" +
                "-----------------------------";
    }

    private void setAmount(double amount) {
        if (amount > 0) {
            this.amount = amount;
        }
        else
            throw new IllegalArgumentException("Invalid amount input, amount should be greater than 0");
    }

    private void setCategory(String category) {
        if (categories.contains(category.toLowerCase())) {
            this.category = category;
        }
        else{
            System.out.println("Invalid category, available categories include:");
            categories.forEach(System.out::println);
            throw new IllegalArgumentException("Category not recognized.");
        }
    }

    private void setDescription(String description) {
        if (description.length() < 255) {
            this.description = description;
        }
        else
            throw new IllegalArgumentException("Description is too long, should be less than 255 characters");
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }
}
