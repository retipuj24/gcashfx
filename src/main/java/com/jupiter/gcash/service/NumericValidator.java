package com.jupiter.gcash.service;

public class NumericValidator {
    
    public static boolean isNumeric(String str) {
        return str != null && str.chars().allMatch(Character::isDigit);
    }
    
}
