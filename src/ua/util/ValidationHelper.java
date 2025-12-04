package ua.util;

class ValidationHelper {

    static boolean isValidString(String value) {
        return value != null && !value.trim().isEmpty();
    }

    static boolean isValidYear(int year) {
        return year > 1900 && year <= java.time.Year.now().getValue();
    }

    static boolean isPositive(double number) {
        return number >= 0;
    }
}
