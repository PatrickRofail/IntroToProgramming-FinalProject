package org.example.util;

//Patrick Rofail 2676129

public class Util {
    /**
     * Converts each space-separated word in a string to Title Case
     *
     * @param str The original string
     * @return To Title Case string
     */
    public static String toTitleCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        String[] words = str.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            if (!words[i].isEmpty()) {
                result += Character.toUpperCase(words[i].charAt(0)) + words[i].substring(1).toLowerCase();
            }
            if (i < words.length - 1) {
                result += " ";
            }
        }
        return result;
    }
}
