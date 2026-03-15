import java.util.Scanner;
// User-defined exception
class InvalidPasswordException extends Exception {
    InvalidPasswordException(String msg) {
        super(msg);
    }
}

public class _24pass {
    // Method to validate password
    static void validatePassword(String pwd) throws InvalidPasswordException {
        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasDigit = false;
        String special = "@*!(){}[]&=";
        for (int i = 0; i < pwd.length(); i++) {
            char ch = pwd.charAt(i);
            if (Character.isLowerCase(ch))
                hasLower = true;
            else if (Character.isUpperCase(ch))
                hasUpper = true;
            else if (Character.isDigit(ch))
                hasDigit = true;
            else if (special.indexOf(ch) == -1)
                throw new InvalidPasswordException(
                        "Invalid special character used"
                );
        }
        if (!hasLower)
            throw new InvalidPasswordException("Password must contain at least one lowercase letter");
        if (!hasUpper)
            throw new InvalidPasswordException("Password must contain at least one uppercase letter");
        if (!hasDigit)
            throw new InvalidPasswordException("Password must contain at least one digit");
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        boolean valid = false;
        while (!valid) {
            try {
                System.out.print("Enter password: ");
                String pwd = s.nextLine();

                validatePassword(pwd);

                System.out.println("Password accepted");
                valid = true;
            }
            catch (InvalidPasswordException e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("Please try again.\n");
            }
            finally {
                System.out.println("Password verification attempted\n");
            }
        }
    }
}
