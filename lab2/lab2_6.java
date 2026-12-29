import java.util.Scanner;

public class UserProfileGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String userName = sc.nextLine();

        System.out.print("Enter your age: ");
        int userAge = sc.nextInt();
        sc.nextLine(); // Consume leftover newline before reading hobby

        System.out.print("Enter your favorite hobby: ");
        String hobby = sc.nextLine();

        System.out.println("Hello " + userName + "! You are " + userAge + " years old and love " + hobby + ".");

        sc.close();
    }
}