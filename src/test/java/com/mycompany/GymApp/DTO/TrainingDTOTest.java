package com.mycompany.GymApp.DTO;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.mycompany.GymApp.model.TrainingType;

class TrainingDTOTest {

    // Assumes TrainingType is an enum with at least one constant.
    private static final TrainingType TYPE = TrainingType.values()[0];
    private static final TrainingType OTHER_TYPE =
            TrainingType.values()[TrainingType.values().length - 1];
    private static final LocalDate DATE = LocalDate.of(2026, 3, 15);

    private TrainingDTO sample() {
        return new TrainingDTO(1L, 2L, "Anna Lee", TYPE, DATE, 60L);
    }

    @Test
    void accessors_returnConstructorValues() {
        TrainingDTO dto = sample();

        assertEquals(1L, dto.traineeId());
        assertEquals(2L, dto.trainerId());
        assertEquals("Anna Lee", dto.trainerName());
        assertEquals(TYPE, dto.trainingType());
        assertEquals(DATE, dto.trainingDate());
        assertEquals(60L, dto.trainingDuration());
    }

    @Test
    void equals_sameValues_areEqualWithSameHashCode() {
        TrainingDTO a = sample();
        TrainingDTO b = sample();

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void equals_differentValues_areNotEqual() {
        TrainingDTO base = sample();

        assertNotEquals(base, new TrainingDTO(9L, 2L, "Anna Lee", TYPE, DATE, 60L));
        assertNotEquals(base, new TrainingDTO(1L, 9L, "Anna Lee", TYPE, DATE, 60L));
        assertNotEquals(base, new TrainingDTO(1L, 2L, "Other", TYPE, DATE, 60L));
        assertNotEquals(base, new TrainingDTO(1L, 2L, "Anna Lee", TYPE, DATE.plusDays(1), 60L));
        assertNotEquals(base, new TrainingDTO(1L, 2L, "Anna Lee", TYPE, DATE, 90L));
        if (TYPE != OTHER_TYPE) {
            assertNotEquals(base, new TrainingDTO(1L, 2L, "Anna Lee", OTHER_TYPE, DATE, 60L));
        }
    }

    @Test
    void equals_nullAndOtherTypes_areNotEqual() {
        TrainingDTO dto = sample();

        assertNotEquals(null, dto);
        assertNotEquals("Anna Lee", dto);
    }

    @Test
    void allowsNullComponents() {
        TrainingDTO dto = new TrainingDTO(null, null, null, null, null, null);

        assertNull(dto.traineeId());
        assertNull(dto.trainerId());
        assertNull(dto.trainerName());
        assertNull(dto.trainingType());
        assertNull(dto.trainingDate());
        assertNull(dto.trainingDuration());
        assertEquals(dto, new TrainingDTO(null, null, null, null, null, null));
    }

    @Test
    void toString_containsComponentNamesAndValues() {
        String text = sample().toString();

        assertTrue(text.contains("TrainingDTO"));
        assertTrue(text.contains("traineeId=1"));
        assertTrue(text.contains("trainerId=2"));
        assertTrue(text.contains("trainerName=Anna Lee"));
        assertTrue(text.contains("trainingType=" + TYPE));
        assertTrue(text.contains("trainingDate=" + DATE));
        assertTrue(text.contains("trainingDuration=60"));
    }
}
