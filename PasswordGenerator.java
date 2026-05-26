package generator;

import java.security.SecureRandom;

public class PasswordGenerator {

    private static final String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String lower = "abcdefghijklmnopqrstuvwxyz";
    private static final String numbers = "0123456789";
    private static final String symbols = "@#$%&*!";

    public static String generate(int length, boolean useUpper, boolean useLower,
                                  boolean useNumbers, boolean useSymbols) {

        String pool = "";

        if (useUpper) pool += upper;
        if (useLower) pool += lower;
        if (useNumbers) pool += numbers;
        if (useSymbols) pool += symbols;

        if (pool.isEmpty()) {
            return "Select at least one option!";
        }

        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            password.append(pool.charAt(random.nextInt(pool.length())));
        }

        return password.toString();
    }
}