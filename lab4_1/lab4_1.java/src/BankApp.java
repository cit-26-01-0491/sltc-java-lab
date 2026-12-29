import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SavingsAccount account = new SavingsAccount();

        System.out.print("Enter Account Number: ");
        account.setAccountNumber(scanner.nextLine().trim());

        System.out.print("Enter Account Holder Name: ");
        account.setAccountHolderName(scanner.nextLine().trim());

        System.out.print("Enter Initial Deposit: ");
        double initialDeposit = scanner.nextDouble();
        account.deposit(initialDeposit);

        System.out.print("Enter Deposit Amount: ");
        double depositAmount = scanner.nextDouble();
        account.deposit(depositAmount);

        System.out.print("Enter Withdrawal Amount: ");
        double withdrawalAmount = scanner.nextDouble();
        account.withdraw(withdrawalAmount);

        account.displayAccountDetails();
        scanner.close();
    }

}
