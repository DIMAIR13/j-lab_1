package ua.util;

public class Utils {

    public static boolean validateString(String s) {
        return ValidationHelper.isValidString(s);
    }

    public static boolean validateYear(int year) {
        return ValidationHelper.isValidYear(year);
    }

    public static boolean validatePositive(double val) {
        return ValidationHelper.isPositive(val);
    }
}
