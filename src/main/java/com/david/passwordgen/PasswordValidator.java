package com.david.passwordgen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class PasswordValidator {

    private final int minLength;
    private static final Pattern UPPER = Pattern.compile(".*[A-Z].*");
    private static final Pattern LOWER = Pattern.compile(".*[a-z].*");
    private static final Pattern DIGIT = Pattern.compile(".*\\d.*");
    private static final Pattern SYMBOL = Pattern.compile(".*[!@#$%^&*()\\-_=+\\[\\]{}|;:,.<>?].*");

    // a tiny list of common passwords to block (extendable)
    private static final List<String> COMMON = Arrays.asList(
            "123456", "password", "123456789", "qwerty", "12345678", "111111", "1234567"
    );

    public PasswordValidator() {
        this(8);
    }

    public PasswordValidator(int minLength) {
        this.minLength = Math.max(1, minLength);
    }

    public static class Result {
        private final boolean valid;
        private final List<String> messages;

        public Result(boolean valid, List<String> messages) {
            this.valid = valid;
            this.messages = messages;
        }

        public boolean isValid() { return valid; }
        public List<String> getMessages() { return messages; }
    }

    public Result validate(String password) {
        List<String> msgs = new ArrayList<>();

        if (password == null || password.isEmpty()) {
            msgs.add("Password is empty.");
            return new Result(false, msgs);
        }

        if (password.length() < minLength) {
            msgs.add("Password must be at least " + minLength + " characters long.");
        }

        if (!UPPER.matcher(password).matches()) {
            msgs.add("Password should contain at least one uppercase letter.");
        }
        if (!LOWER.matcher(password).matches()) {
            msgs.add("Password should contain at least one lowercase letter.");
        }
        if (!DIGIT.matcher(password).matches()) {
            msgs.add("Password should contain at least one digit.");
        }
        if (!SYMBOL.matcher(password).matches()) {
            msgs.add("Password should contain at least one special symbol (!@#$... etc).");
        }

        String lower = password.toLowerCase();
        for (String c : COMMON) {
            if (lower.contains(c)) {
                msgs.add("Password contains a common sequence or password: " + c);
            }
        }

        // simple check for repeated sequences like "abcdabcd" or long runs
        if (hasRepeatedSubstring(password)) {
            msgs.add("Password contains repeated substrings.");
        }

        boolean valid = msgs.isEmpty();
        if (valid) msgs.add("All checks passed.");

        return new Result(valid, msgs);
    }

    private boolean hasRepeatedSubstring(String s) {
        int n = s.length();
        for (int len = 1; len <= n / 2; len++) {
            if (n % len == 0) {
                String sub = s.substring(0, len);
                StringBuilder sb = new StringBuilder();
                for (int k = 0; k < n / len; k++) sb.append(sub);
                if (sb.toString().equals(s)) return true;
            }
        }
        return false;
    }
}
