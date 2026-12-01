import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Hello, friend!");

        System.out.println("Type your name: ");
        String name =  scanner.nextLine();

        System.out.println("Great, now type your age: ");
        int age = scanner.nextInt();

        System.out.println("Welcome back, " + name + "!" + ", you are " + age + " years old.");

        scanner.close();
    }
}
