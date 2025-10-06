import java.util.Scanner;

class Calculator {
    private double x;
    private double y;

    // Setters
    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    // Getters
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    // Operations
    public double add() {
        return x + y;
    }

    public double subtract() {
        return x - y;
    }

    public double multiply() {
        return x * y;
    }

    public double divide() {
        if (y == 0) {
            throw new ArithmeticException("Error: Cannot divide by zero.");
        }
        return x / y;
    }

    public double remainder() {
        if (y == 0) {
            throw new ArithmeticException("Error: Cannot compute remainder with divisor zero.");
        }
        return x % y;
    }
}

public class CalculatorApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calc = new Calculator();

        try {
            System.out.print("Enter value for x: ");
            double x = scanner.nextDouble();
            calc.setX(x);

            System.out.print("Enter value for y: ");
            double y = scanner.nextDouble();
            calc.setY(y);

            System.out.println("Addition: " + calc.add());
            System.out.println("Subtraction: " + calc.subtract());
            System.out.println("Multiplication: " + calc.multiply());

            try {
                System.out.println("Division: " + calc.divide());
                System.out.println("Remainder: " + calc.remainder());
            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter numeric values.");
        } finally {
            scanner.close();
        }
    }
}
