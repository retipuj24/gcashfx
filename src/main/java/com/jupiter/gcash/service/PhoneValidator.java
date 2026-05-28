package com.jupiter.gcash.service;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class PhoneValidator {
    // Regex for basic 10-digit formats like 123-456-7890 or 1234567890
    private static final Pattern PHONE_PATTERN = Pattern.compile( "^(\\+\\d{1,3}( )?)?((\\(\\d{3}\\))|\\d{3})[- .]?\\d{3}[- .]?\\d{4}$" 
      + "|^(\\+\\d{1,3}( )?)?(\\d{3}[ ]?){2}\\d{3}$" 
      + "|^(\\+\\d{1,3}( )?)?(\\d{3}[ ]?)(\\d{2}[ ]?){2}\\d{2}$");

    // public static void main(String[] args) {
    //     String testNumber1 = "212-555-1234";
    //     String testNumber2 = "2125551234";

    //     System.out.println(isValid(testNumber1)); // true
    //     System.out.println(isValid(testNumber2)); // true
    // }

    public static boolean isValid(String phone) {
        if (phone == null || phone.isBlank()) { // String#isBlank() is a useful Java 11 feature
            return false;
        }
        Matcher matcher = PHONE_PATTERN.matcher(phone);
        return matcher.matches();
    }
}

