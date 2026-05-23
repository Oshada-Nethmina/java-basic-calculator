import java.util.Scanner;

public class BasicCalculator {
    // Method for addition
    public static double add(double a, double b) {
        return a + b;
    }

    // Method for subtraction
    public static double subtract(double a, double b) {
        return a - b;
    }

    // Method for multiplication
    public static double multiply(double a, double b) {
        return a * b;
    }

    // Method for division
    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        char choice;

        do {
            System.out.println("\n===== BASIC CALCULATOR =====");

            // User input
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();

            // Operation menu
            System.out.println("\nChoose Operation:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");

            System.out.print("Enter your choice (1-4): ");
            int operation = scanner.nextInt();

            double result;

            switch (operation) {

                case 1:
                    result = add(num1, num2);
                    System.out.println("Result: " + result);
                    break;

                case 2:
                    result = subtract(num1, num2);
                    System.out.println("Result: " + result);
                    break;

                case 3:
                    result = multiply(num1, num2);
                    System.out.println("Result: " + result);
                    break;

                case 4:
                    result = divide(num1, num2);
                    System.out.println("Result: " + result);
                    break;

                default:
                    System.out.println("Invalid operation selected.");
            }

            System.out.print("\nDo you want to continue? (y/n): ");
            choice = scanner.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        System.out.println("Calculator Closed.");
        scanner.close();
    }
}
