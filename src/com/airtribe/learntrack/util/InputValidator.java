package com.airtribe.learntrack.util;

public class InputValidator {
    //Use of static variables/methods validate inputs.
    public static boolean isPresent(String value){
        return value != null && !value.trim().isEmpty();
    }

    public static boolean isValidEmail(String email){
        return isPresent(email) && email.contains("@") && email.contains(".");
    }

    public static boolean isPositive(int value){
        return value > 0;
    }
}
