package tech.work.util;

public class StringUtility {

    public static boolean isNull(String string) {
        return ((string == null) || string.isEmpty());
    }

    public static boolean isNotNull(String string) {
        return !StringUtility.isNull(string);
    }

}
