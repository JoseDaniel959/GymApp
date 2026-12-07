package com.mycompany.GymApp.DTO;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TrainerDTOTest {

    @Test
    void accessors_returnConstructorValues() {
        TrainerDTO dto = new TrainerDTO("Anna", "Lee", "Yoga");

        assertEquals("Anna", dto.firstName());
        assertEquals("Lee", dto.lastName());
        assertEquals("Yoga", dto.specialization());
    }

    @Test
    void equals_sameValues_areEqualWithSameHashCode() {
        TrainerDTO a = new TrainerDTO("Anna", "Lee", "Yoga");
        TrainerDTO b = new TrainerDTO("Anna", "Lee", "Yoga");

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void equals_differentValues_areNotEqual() {
        TrainerDTO base = new TrainerDTO("Anna", "Lee", "Yoga");

        assertNotEquals(base, new TrainerDTO("Maria", "Lee", "Yoga"));
        assertNotEquals(base, new TrainerDTO("Anna", "Kim", "Yoga"));
        assertNotEquals(base, new TrainerDTO("Anna", "Lee", "Crossfit"));
    }

    @Test
    void equals_nullAndOtherTypes_areNotEqual() {
        TrainerDTO dto = new TrainerDTO("Anna", "Lee", "Yoga");

        assertNotEquals(null, dto);
        assertNotEquals("Anna", dto);
    }

    @Test
    void allowsNullComponents() {
        TrainerDTO dto = new TrainerDTO(null, null, null);

        assertNull(dto.firstName());
        assertNull(dto.lastName());
        assertNull(dto.specialization());
        assertEquals(dto, new TrainerDTO(null, null, null));
    }

    @Test
    void toString_containsComponentNamesAndValues() {
        String text = new TrainerDTO("Anna", "Lee", "Yoga").toString();

        assertTrue(text.contains("TrainerDTO"));
        assertTrue(text.contains("firstName=Anna"));
        assertTrue(text.contains("lastName=Lee"));
        assertTrue(text.contains("specialization=Yoga"));
    }
}