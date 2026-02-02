import java.util.Scanner;

public class PasswordStrengthChecker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        checkStrength(password);

        sc.close();
    }

    public static void checkStrength(String password) {

        int length = password.length();

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } else if (Character.isLowerCase(ch)) {
                hasLower = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            } else {
                hasSpecial = true;
            }
        }

        if (length < 6) {
            System.out.println("Password Strength: WEAK");
        } else if (length >= 8 && hasUpper && hasLower && hasDigit && hasSpecial) {
            System.out.println("Password Strength: STRONG");
        } else if (length >= 6 && hasUpper && hasLower && hasDigit) {
            System.out.println("Password Strength: MEDIUM");
        } else {
            System.out.println("Password Strength: WEAK");
        }
    }
}
