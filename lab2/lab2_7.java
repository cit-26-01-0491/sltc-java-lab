import java.util.Scanner;

public class EmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Type (1, 2, or 3): ");
        int type = sc.nextInt();

        System.out.print("Enter Basic Salary: ");
        double basicSalary = sc.nextDouble();

        System.out.print("Enter Overtime Hours: ");
        double otHours = sc.nextDouble();

        double otRate = 0;
        if (type == 1) {
            otRate = 1000;
        } else if (type == 2) {
            otRate = 1500;
        } else if (type == 3) {
            otRate = 1700;
        } else {
            System.out.println("Invalid Employee Type");
        }

        double totalSalary = basicSalary + (otHours * otRate);
        System.out.println("Total Salary: " + totalSalary);

        sc.close();
    }
}