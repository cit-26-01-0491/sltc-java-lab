import java.util.Scanner;

public class EmployeeApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Employee employee = new Employee();

        System.out.print("Enter Employee ID: ");
        employee.setEmployeeId(scanner.nextInt());
        scanner.nextLine(); // consume newline

        System.out.print("Enter Employee Name: ");
        employee.setEmployeeName(scanner.nextLine());

        System.out.print("Enter Basic Salary: ");
        employee.setBasicSalary(scanner.nextDouble());

        System.out.print("Enter Performance Rating (1-5): ");
        employee.setPerformanceRating(scanner.nextInt());

        employee.displayEmployeeDetails();
        System.out.println("END");

        scanner.close();
    }
}