import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Salary Calculator");
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Hours worked: ");
        double hoursWorked = scanner.nextDouble();

        System.out.print("Hourly rate: ");
        double hourlyRate = scanner.nextDouble();

        salaryCalculator(hoursWorked, hourlyRate);
        scanner.close();
    }

    static void salaryCalculator(double hoursWorked, double hourlyRate) {
        double salary = hoursWorked * hourlyRate;
        System.out.println("Salary: " + salary);
    }
}
