import java.util.Scanner;
class RethrowFinally {
    void divide(int a, int b) {
        try {
            int result = a / b;
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Exception caught in divide(): Division by zero");
            throw e;   // re-throwing exception
        }
        finally {
            System.out.println("Finally block in divide() executed");
        }
    }
}

public class _23tf {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        RethrowFinally obj = new RethrowFinally(); // object creation
        try {
            System.out.print("Enter first number: ");
            int x = s.nextInt();
            System.out.print("Enter second number: ");
            int y = s.nextInt();
            obj.divide(x, y);  // calling non-static method
        }
        catch (ArithmeticException e) {
            System.out.println("Exception handled in main()");
        }S
        finally {
            System.out.println("Finally block in main() executed");
        }
    }
}
