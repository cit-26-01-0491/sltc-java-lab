
public class LibraryApp {
    public static void main(String[] args) {
        // Create two Book objects[cite: 1]
        Book book1 = new Book();
        Book book2 = new Book();

        // Assign values to the attributes of the first book[cite: 1]
        book1.title = "Clean Code";
        book1.author = "Robert C. Martin";
        book1.price = 45.00;

        // Assign values to the attributes of the second book[cite: 1]
        book2.title = "Effective Java";
        book2.author = "Joshua Bloch";
        book2.price = 50.00;

        // Apply a 10% discount to the first book[cite: 1]
        book1.applyDiscount(10);

        // Display details for both books[cite: 1]
        System.out.println("Book 1 Details (After 10% Discount):");
        book1.displayBookDetails();

        System.out.println("Book 2 Details:");
        book2.displayBookDetails();
    }
}