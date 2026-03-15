import java.util.Scanner;
// User-defined exception
class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        super(msg);
    }
}

public class _22usex{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        try {
            System.out.print("Enter age: ");
            int age = s.nextInt();
            if (age < 18) {
                throw new InvalidAgeException("Age must be 18 or above");
            }
            System.out.println("Access granted");
        }
        catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
