package com.jupiter.gcash.service;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class EmailValidator {

    // Standard OWASP validation regex for email addresses
    private static final String EMAIL_REGEX = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
    private static final Pattern PATTERN = Pattern.compile(EMAIL_REGEX);

    public static boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        Matcher matcher = PATTERN.matcher(email);
        return matcher.matches();
    }

    // public static void main(String[] args) {
    //     String testEmail = "user@example.com";
    //     System.out.println("Is valid? " + isValidEmail(testEmail));
    // }
}

