import java.util.*;
import java.time.*;
import java.time.format.*;

public class PassportValidation {
    static String getName(Scanner sc) {
        System.out.print("Enter passport holder name: ");
        String name = sc.nextLine();
        return name.trim().toUpperCase();
    }

    static LocalDate getExpiryDate(Scanner sc) {
        System.out.print("Enter passport expiry date (yyyy-MM-dd): ");
        String date = sc.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.parse(date, formatter);
    }

    static void validatePassport(String name, LocalDate expiryDate) {
        LocalDate today = LocalDate.now();

        System.out.println("\nPassport Holder: " + name);
        System.out.println("Current Date: " + today);
        System.out.println("Expiry Date: " + expiryDate);

        if (expiryDate.isAfter(today)) {
            long days = 0;
            LocalDate temp = today;

            while (temp.isBefore(expiryDate)) {
                temp = temp.plusDays(1);
                days++;
            }

            System.out.println("Passport is Valid");
            System.out.println("Days until expiry: " + days);
        } else {
            long days = 0;
            LocalDate temp = expiryDate;

            while (temp.isBefore(today)) {
                temp = temp.plusDays(1);
                days++;
            }

            System.out.println("Passport is Expired");
            System.out.println("Days past expiry: " + days);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = getName(sc);
        LocalDate expiryDate = getExpiryDate(sc);

        validatePassport(name, expiryDate);

        sc.close();
    }
}