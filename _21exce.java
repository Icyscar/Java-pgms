import java.util.Scanner;
public class _21exce {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        try {
            System.out.print("Enter first number: ");
            int a = s.nextInt();
            System.out.print("Enter second number: ");
            int b = s.nextInt();
            int result = a / b;   // may cause ArithmeticException
            System.out.println("Result: " + result);
            int arr[] = new int[5];
            arr[10] = 50;        // may cause ArrayIndexOutOfBoundsException
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index is out of range");
        }
        catch (Exception e) {
            System.out.println("General Error: " + e);
        }
    }
}
