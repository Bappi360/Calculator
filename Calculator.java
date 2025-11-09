import java.util.InputMismatchException;
import java.util.Scanner;

class Calculator {

    // Method for Addition
    public static double add(double a, double b) {
        return a + b;
    }

    // Method for Subtraction
    public static double subtract(double a, double b) {
        return a - b;
    }

    // Method for Multiplication
    public static double multiply(double a, double b) {
        return a * b;
    }

    // Method for Division
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return a / b;
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Simple Calculator (type 'q' to quit)");

        while (true) {
            try {
                System.out.print("\nEnter first number (or q to quit): ");
                String s1 = sc.next();
                if (s1.equalsIgnoreCase("q")) break;
                double a = Double.parseDouble(s1);

                System.out.print("Enter second number (or q to quit): ");
                String s2 = sc.next();
                if (s2.equalsIgnoreCase("q")) break;
                double b = Double.parseDouble(s2);

                System.out.println("\nChoose operation:");
                System.out.println("1. Addition (+)");
                System.out.println("2. Subtraction (-)");
                System.out.println("3. Multiplication (*)");
                System.out.println("4. Division (/)");
                System.out.print("Enter your choice (1-4): ");
                int choice = sc.nextInt();

                double result;
                switch (choice) {
                    case 1:
                        result = add(a, b);
                        System.out.println("Result: " + result);
                        break;
                    case 2:
                        result = subtract(a, b);
                        System.out.println("Result: " + result);
                        break;
                    case 3:
                        result = multiply(a, b);
                        System.out.println("Result: " + result);
                        break;
                    case 4:
                        try {
                            result = divide(a, b);
                            System.out.println("Result: " + result);
                        } catch (ArithmeticException ex) {
                            System.out.println("Error: " + ex.getMessage());
                        }
                        break;
                    default:
                        System.out.println("Invalid choice (choose 1-4).");
                }

                // consume remainder of line to prepare for next loop
                sc.nextLine();

            } catch (NumberFormatException nf) {
                System.out.println("Invalid number format. Please enter a valid number (e.g. 12.5).");
                sc.nextLine(); // clear buffer
            } catch (InputMismatchException ime) {
                System.out.println("Invalid input. Please try again.");
                sc.nextLine(); // clear buffer
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
                sc.nextLine();
            }
        }

        System.out.println("Calculator exited. Goodbye!");
        sc.close();
    }
}
