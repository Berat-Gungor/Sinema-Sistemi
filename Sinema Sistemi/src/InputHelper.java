import java.util.Scanner;

public class InputHelper {

    public static int getInt(Scanner scanner, String message) {

        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Geçersiz giriş! Tekrar deneyin.");
            }
        }
    }

    public static double getDouble(Scanner scanner, String message) {

        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Geçersiz giriş! Tekrar deneyin.");
            }
        }
    }
}
