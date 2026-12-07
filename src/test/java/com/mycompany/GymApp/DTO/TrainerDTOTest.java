package com.mycompany.GymApp.DTO;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.mycompany.GymApp.model.TrainingType;

class TrainerDTOTest {

    @Test
    void accessors_returnConstructorValues() {
        TrainerDTO dto = new TrainerDTO("Anna", "Lee", TrainingType.YOGA);

        assertEquals("Anna", dto.firstName());
        assertEquals("Lee", dto.lastName());
        assertEquals(TrainingType.YOGA, dto.specialization());
    }

    @Test
    void equals_sameValues_areEqualWithSameHashCode() {
        TrainerDTO a = new TrainerDTO("Anna", "Lee", TrainingType.YOGA);
        TrainerDTO b = new TrainerDTO("Anna", "Lee", TrainingType.YOGA);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void equals_differentValues_areNotEqual() {
        TrainerDTO base = new TrainerDTO("Anna", "Lee", TrainingType.YOGA);

        assertNotEquals(base, new TrainerDTO("Maria", "Lee", TrainingType.YOGA));
        assertNotEquals(base, new TrainerDTO("Anna", "Kim", TrainingType.YOGA));
        assertNotEquals(base, new TrainerDTO("Anna", "Lee", TrainingType.PILATES));
    }

    @Test
    void equals_nullAndOtherTypes_areNotEqual() {
        TrainerDTO dto = new TrainerDTO("Anna", "Lee", TrainingType.YOGA);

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
        String text = new TrainerDTO("Anna", "Lee", TrainingType.YOGA).toString();

        assertTrue(text.contains("TrainerDTO"));
        assertTrue(text.contains("firstName=Anna"));
        assertTrue(text.contains("lastName=Lee"));
        assertTrue(text.contains("specialization=" + TrainingType.YOGA));
    }
}