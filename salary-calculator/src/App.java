import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Salary Calculator");
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Hours worked: ");
        int hoursWorked = scanner.nextInt();

        System.out.print("Hourly rate: ");
        double hourlyRate = scanner.nextDouble();

        salaryCalculator(hoursWorked, hourlyRate);
        scanner.close();
    }

    static void salaryCalculator(int hoursWorked, double hourlyRate) {
        double salary = hoursWorked * hourlyRate;
        System.out.println("Salary: " + salary);
    }
}
