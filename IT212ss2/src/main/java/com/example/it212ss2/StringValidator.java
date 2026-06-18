package com.example.it212ss2;
import java.util.regex.Pattern;

public class StringValidator {

    private static final Pattern SPECIAL_CHARACTER_PATTERN =
            Pattern.compile("[^a-zA-Z0-9]");

    public static boolean hasSpecialCharacter(String input) {

        if (input == null) {
            return false;
        }

        return SPECIAL_CHARACTER_PATTERN
                .matcher(input)
                .find();
    }

    public static void main(String[] args) {

        System.out.println(hasSpecialCharacter("Hello123"));
        System.out.println(hasSpecialCharacter("Hello@123"));
    }
}