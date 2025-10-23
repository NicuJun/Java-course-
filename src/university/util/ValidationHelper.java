package university.util;

class ValidationHelper {
    static boolean isNonEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    static boolean isPositiveNumber(int value) {
        return value > 0;
    }

    static boolean isValidYear(int year) {
        return year > 1000 && year <= java.time.Year.now().getValue();
    }
}
