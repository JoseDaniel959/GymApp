package com.mycompany.GymApp.Utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class UserNameGeneratorTest {

    @Test
    @DisplayName("Joins first and last name with a dot")
    void generate_joinsNamesWithDot() {
        assertEquals("John.Doe", UserNameGenerator.generate("John", "Doe"));
    }

    @ParameterizedTest
    @CsvSource({
            "Jane, Smith, Jane.Smith",
            "Anna, Lee, Anna.Lee",
            "Maria, Garcia, Maria.Garcia"
    })
    @DisplayName("Generates firstName.lastName for several inputs")
    void generate_variousNames(String firstName, String lastName, String expected) {
        assertEquals(expected, UserNameGenerator.generate(firstName, lastName));
    }

    @Test
    @DisplayName("Preserves the original casing")
    void generate_preservesCasing() {
        assertEquals("jOHN.dOE", UserNameGenerator.generate("jOHN", "dOE"));
    }

    @Test
    @DisplayName("Does not trim or modify whitespace")
    void generate_doesNotTrimWhitespace() {
        assertEquals(" John . Doe ", UserNameGenerator.generate(" John ", " Doe "));
    }

    @Test
    @DisplayName("Keeps special and non-ASCII characters")
    void generate_keepsSpecialCharacters() {
        assertEquals("José.Muñoz", UserNameGenerator.generate("José", "Muñoz"));
        assertEquals("Mary-Ann.O'Neil", UserNameGenerator.generate("Mary-Ann", "O'Neil"));
    }

    @Test
    @DisplayName("Empty first name still includes the separator")
    void generate_emptyFirstName() {
        assertEquals(".Doe", UserNameGenerator.generate("", "Doe"));
    }

    @Test
    @DisplayName("Empty last name still includes the separator")
    void generate_emptyLastName() {
        assertEquals("John.", UserNameGenerator.generate("John", ""));
    }

    @Test
    @DisplayName("Both names empty returns only the separator")
    void generate_bothEmpty() {
        assertEquals(".", UserNameGenerator.generate("", ""));
    }

    @Test
    @DisplayName("Null names are concatenated as the text 'null'")
    void generate_nullNames() {
        // Documents current behavior: string concatenation turns null into "null".
        assertEquals("null.Doe", UserNameGenerator.generate(null, "Doe"));
        assertEquals("John.null", UserNameGenerator.generate("John", null));
        assertEquals("null.null", UserNameGenerator.generate(null, null));
    }

    @Test
    @DisplayName("Same inputs always produce the same output")
    void generate_isDeterministic() {
        assertEquals(
                UserNameGenerator.generate("John", "Doe"),
                UserNameGenerator.generate("John", "Doe"));
    }
}