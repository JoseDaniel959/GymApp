package com.mycompany.GymApp.Utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordGeneratorTest {

    private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
            + "abcdefghijklmnopqrstuvwxyz"
            + "0123456789"
            + "!@#$%^&*()-_=+[]{};:,.<>?";

    @Test
    void generatePassword_withLength_returnsPasswordOfThatLength() {
        String password = PasswordGenerator.generatePassword(16);

        assertEquals(16, password.length());
    }

    @Test
    void generatePassword_withoutArguments_returnsDefaultLengthOfSixty() {
        String password = PasswordGenerator.generatePassword();

        assertEquals(60, password.length());
    }

    @Test
    void generatePassword_usesOnlyAllowedCharacters() {
        String password = PasswordGenerator.generatePassword(200);

        for (char c : password.toCharArray()) {
            assertTrue(ALPHABET.indexOf(c) >= 0, "Unexpected character: " + c);
        }
    }
}