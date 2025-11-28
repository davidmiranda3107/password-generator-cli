package com.david.passwordgen;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PasswordGenerator {

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+[]{}|;:,.<>?";

    private final SecureRandom random = new SecureRandom();

    public String generate(int length, boolean requireUpper, boolean requireLower,
                           boolean requireDigits, boolean requireSymbols) {
        if (length < 1) throw new IllegalArgumentException("Length must be >= 1");

        StringBuilder allowed = new StringBuilder();
        List<Character> guaranteed = new ArrayList<>();

        if (requireUpper) {
            allowed.append(UPPER);
            guaranteed.add(randomChar(UPPER));
        }
        if (requireLower) {
            allowed.append(LOWER);
            guaranteed.add(randomChar(LOWER));
        }
        if (requireDigits) {
            allowed.append(DIGITS);
            guaranteed.add(randomChar(DIGITS));
        }
        if (requireSymbols) {
            allowed.append(SYMBOLS);
            guaranteed.add(randomChar(SYMBOLS));
        }

        if (allowed.length() == 0) {
            allowed.append(UPPER).append(LOWER).append(DIGITS).append(SYMBOLS);
        }

        List<Character> pwChars = new ArrayList<>(guaranteed);
        for (int i = pwChars.size(); i < length; i++) {
            pwChars.add(randomChar(allowed.toString()));
        }

        Collections.shuffle(pwChars, random);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Math.min(length, pwChars.size()); i++) sb.append(pwChars.get(i));

        return sb.toString();
    }

    private char randomChar(String s) {
        int idx = random.nextInt(s.length());
        return s.charAt(idx);
    }
}
