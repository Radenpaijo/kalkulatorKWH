package util;

/**
 * Utility simple validation for user input strings.
 */
public class Validator {
    public static boolean isNonEmpty(String s) {
        return s != null && !s.trim().isEmpty();
    }
    public static boolean isPositiveDouble(String s) {
        try { return Double.parseDouble(s) >= 0; } catch (Exception e) { return false; }
    }
    public static boolean isPositiveInt(String s) {
        try { return Integer.parseInt(s) >= 0; } catch (Exception e) { return false; }
    }
}
