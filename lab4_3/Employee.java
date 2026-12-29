public class Employee {
    private int employeeId;
    private String employeeName;
    private double basicSalary;
    private int performanceRating;

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        if (basicSalary >= 0) {
            this.basicSalary = basicSalary;
        } else {
            System.out.println("Invalid salary! Basic salary cannot be negative.");
        }
    }

    public int getPerformanceRating() {
        return performanceRating;
    }

    public void setPerformanceRating(int performanceRating) {
        if (performanceRating >= 1 && performanceRating <= 5) {
            this.performanceRating = performanceRating;
        } else {
            System.out.println("Invalid rating! Performance rating must be between 1 and 5.");
        }
    }

    public double calculateBonus() {
        double rate;
        switch (performanceRating) {
            case 5:
                rate = 0.20;
                break;
            case 4:
                rate = 0.15;
                break;
            case 3:
                rate = 0.10;
                break;
            case 2:
                rate = 0.05;
                break;
            case 1:
            default:
                rate = 0.0;
                break;
        }
        return basicSalary * rate;
    }

    public double calculateTotalSalary() {
        return basicSalary + calculateBonus();
    }

    public void displayEmployeeDetails() {
        System.out.println("Employee Details:");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Performance Rating: " + performanceRating);
        System.out.println("Bonus: " + calculateBonus());
        System.out.println("Total Salary: " + calculateTotalSalary());
    }
}