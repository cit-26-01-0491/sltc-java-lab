
public class Book {
   
    String title;
    String author;
    double price;

    
    public void applyDiscount(double percentage) {
        double discountAmount = price * (percentage / 100.0);
        price = price - discountAmount;
    }

 
    public void displayBookDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.printf("Price: $%.2f%n", price);
        System.out.println("-------------------------");
    }
}