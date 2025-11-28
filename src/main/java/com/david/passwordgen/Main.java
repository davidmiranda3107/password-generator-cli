package com.david.passwordgen;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Password Generator CLI ===");

        System.out.print("Set minimum password length (press Enter for default 8): ");
        String minInput = scanner.nextLine().trim();
        int minLen = 8;
        if (!minInput.isEmpty()) {
            try {
                minLen = Integer.parseInt(minInput);
                if (minLen < 1) minLen = 8;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Using default 8.");
                minLen = 8;
            }
        }

        PasswordGenerator generator = new PasswordGenerator();
        PasswordValidator validator = new PasswordValidator(minLen);

        while (true) {
            System.out.println("\nOptions:");
            System.out.println("1. Generate password");
            System.out.println("2. Validate a password");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            String input = scanner.nextLine().trim();

            if (input.equals("1")) {
                System.out.print("Length (e.g. 12): ");
                int length = Integer.parseInt(scanner.nextLine().trim());

                System.out.print("Require uppercase? (y/n): ");
                boolean upper = scanner.nextLine().trim().equalsIgnoreCase("y");

                System.out.print("Require lowercase? (y/n): ");
                boolean lower = scanner.nextLine().trim().equalsIgnoreCase("y");

                System.out.print("Require digits? (y/n): ");
                boolean digits = scanner.nextLine().trim().equalsIgnoreCase("y");

                System.out.print("Require symbols? (y/n): ");
                boolean symbols = scanner.nextLine().trim().equalsIgnoreCase("y");

                String pw = generator.generate(length, upper, lower, digits, symbols);
                System.out.println("\nGenerated password:\n" + pw);

                PasswordValidator.Result res = validator.validate(pw);
                System.out.println("\nValidation summary: " + (res.isValid() ? "PASS" : "FAIL"));
                res.getMessages().forEach(System.out::println);

            } else if (input.equals("2")) {
                System.out.print("Enter password to validate: ");
                String toValidate = scanner.nextLine();
                PasswordValidator.Result res = validator.validate(toValidate);
                System.out.println("\nValidation summary: " + (res.isValid() ? "PASS" : "FAIL"));
                res.getMessages().forEach(System.out::println);

            } else if (input.equals("3")) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}