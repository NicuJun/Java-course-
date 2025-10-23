package university.util;

public class Utils {
    public static boolean validateString(String value) {
        return ValidationHelper.isNonEmpty(value);
    }

    public static boolean validateYear(int year) {
        return ValidationHelper.isValidYear(year);
    }

    public static void printSeparator() {
        System.out.println("-------------------------");
    }
}
