import java.util.Scanner;

public class ProductApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // (a) Create a Product object
        Product product = new Product();

        // (b) Accept user input using setters
        System.out.print("Enter Product ID: ");
        product.setProductId(scanner.nextInt());
        scanner.nextLine(); // consume newline

        System.out.print("Enter Product Name: ");
        product.setProductName(scanner.nextLine());

        System.out.print("Enter Price: ");
        product.setPrice(scanner.nextDouble());

        System.out.print("Enter Quantity: ");
        product.setQuantity(scanner.nextInt());

        // (c) Display product details
        product.displayDetails();

        // (d) Display total stock value
        double totalValue = product.calculateTotalValue();
        System.out.println("Total Value  : " + totalValue);

        scanner.close();
    }
}