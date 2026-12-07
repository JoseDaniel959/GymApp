package com.mycompany.GymApp.DTO;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class TraineeDTOTest {

    private static final LocalDate DOB = LocalDate.of(1995, 5, 20);

    @Test
    void accessors_returnConstructorValues() {
        TraineeDTO dto = new TraineeDTO("John", "Doe", DOB, "123 Main St");

        assertEquals("John", dto.firstName());
        assertEquals("Doe", dto.lastName());
        assertEquals(DOB, dto.dateOfBirth());
        assertEquals("123 Main St", dto.address());
    }

    @Test
    void equals_sameValues_areEqualWithSameHashCode() {
        TraineeDTO a = new TraineeDTO("John", "Doe", DOB, "123 Main St");
        TraineeDTO b = new TraineeDTO("John", "Doe", DOB, "123 Main St");

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void equals_differentValues_areNotEqual() {
        TraineeDTO base = new TraineeDTO("John", "Doe", DOB, "123 Main St");

        assertNotEquals(base, new TraineeDTO("Jane", "Doe", DOB, "123 Main St"));
        assertNotEquals(base, new TraineeDTO("John", "Smith", DOB, "123 Main St"));
        assertNotEquals(base, new TraineeDTO("John", "Doe", DOB.plusDays(1), "123 Main St"));
        assertNotEquals(base, new TraineeDTO("John", "Doe", DOB, "456 Other St"));
    }

    @Test
    void equals_nullAndOtherTypes_areNotEqual() {
        TraineeDTO dto = new TraineeDTO("John", "Doe", DOB, "123 Main St");

        assertNotEquals(null, dto);
        assertNotEquals("John", dto);
    }

    @Test
    void allowsNullComponents() {
        TraineeDTO dto = new TraineeDTO(null, null, null, null);

        assertNull(dto.firstName());
        assertNull(dto.lastName());
        assertNull(dto.dateOfBirth());
        assertNull(dto.address());
        assertEquals(dto, new TraineeDTO(null, null, null, null));
    }

    @Test
    void toString_containsComponentNamesAndValues() {
        String text = new TraineeDTO("John", "Doe", DOB, "123 Main St").toString();

        assertTrue(text.contains("TraineeDTO"));
        assertTrue(text.contains("firstName=John"));
        assertTrue(text.contains("lastName=Doe"));
        assertTrue(text.contains("dateOfBirth=" + DOB));
        assertTrue(text.contains("address=123 Main St"));
    }
}