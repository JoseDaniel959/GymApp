package com.mycompany.GymApp.Utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordGeneratorTest {

    // Same alphabet as PasswordGenerator (it is private there).
    private static final String SPECIALS = "!@#$%^&*()-_=+[]{};:,.<>?";
    private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
            + "abcdefghijklmnopqrstuvwxyz"
            + "0123456789"
            + SPECIALS;

    // ---------- length ----------

    @Test
    @DisplayName("Default password has length 10")
    void generatePassword_default_hasLengthTen() {
        String password = PasswordGenerator.generatePassword();

        assertNotNull(password);
        assertEquals(10, password.length());
    }

    @ParameterizedTest
    @ValueSource(ints = { 1, 5, 8, 10, 16, 32, 128, 1000 })
    @DisplayName("Password has the requested length")
    void generatePassword_hasRequestedLength(int length) {
        assertEquals(length, PasswordGenerator.generatePassword(length).length());
    }

    @Test
    @DisplayName("Length 0 returns an empty string")
    void generatePassword_zeroLength_returnsEmptyString() {
        assertEquals("", PasswordGenerator.generatePassword(0));
    }

    @ParameterizedTest
    @ValueSource(ints = { -1, -10, Integer.MIN_VALUE })
    @DisplayName("Negative length throws NegativeArraySizeException")
    void generatePassword_negativeLength_throws(int length) {
        // Documents current behavior: StringBuilder(int) rejects negative capacities.
        assertThrows(NegativeArraySizeException.class,
                () -> PasswordGenerator.generatePassword(length));
    }

    // ---------- content ----------

    @Test
    @DisplayName("Every character belongs to the allowed alphabet")
    void generatePassword_usesOnlyAllowedCharacters() {
        String password = PasswordGenerator.generatePassword(5000);

        for (char c : password.toCharArray()) {
            assertTrue(ALPHABET.indexOf(c) >= 0, "Unexpected character: " + c);
        }
    }

    @Test
    @DisplayName("Default password uses only allowed characters")
    void generatePassword_default_usesOnlyAllowedCharacters() {
        for (int i = 0; i < 200; i++) {
            for (char c : PasswordGenerator.generatePassword().toCharArray()) {
                assertTrue(ALPHABET.indexOf(c) >= 0, "Unexpected character: " + c);
            }
        }
    }

    @Test
    @DisplayName("A long password contains uppercase, lowercase, digits and specials")
    void generatePassword_longPassword_containsAllCharacterClasses() {
        String password = PasswordGenerator.generatePassword(5000);

        assertTrue(password.chars().anyMatch(Character::isUpperCase), "No uppercase letter");
        assertTrue(password.chars().anyMatch(Character::isLowerCase), "No lowercase letter");
        assertTrue(password.chars().anyMatch(Character::isDigit), "No digit");
        assertTrue(password.chars().anyMatch(c -> SPECIALS.indexOf(c) >= 0), "No special character");
    }

    @Test
    @DisplayName("A very long password uses every character of the alphabet")
    void generatePassword_veryLongPassword_coversWholeAlphabet() {
        String password = PasswordGenerator.generatePassword(20000);

        Set<Character> seen = new HashSet<>();
        for (char c : password.toCharArray()) {
            seen.add(c);
        }

        for (char expected : ALPHABET.toCharArray()) {
            assertTrue(seen.contains(expected), "Character never generated: " + expected);
        }
    }

    // ---------- randomness ----------

    @Test
    @DisplayName("Consecutive passwords are different")
    void generatePassword_consecutiveCalls_differ() {
        assertNotEquals(
                PasswordGenerator.generatePassword(32),
                PasswordGenerator.generatePassword(32));
    }

    @Test
    @DisplayName("Many default passwords are practically all unique")
    void generatePassword_manyCalls_areUnique() {
        Set<String> passwords = new HashSet<>();
        int total = 1000;

        for (int i = 0; i < total; i++) {
            passwords.add(PasswordGenerator.generatePassword());
        }

        assertEquals(total, passwords.size());
    }
}