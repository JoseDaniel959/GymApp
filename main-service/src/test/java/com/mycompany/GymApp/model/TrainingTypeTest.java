package com.mycompany.GymApp.model;
 
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
 
import java.lang.reflect.Field;
import java.util.List;
 
import org.junit.jupiter.api.Test;
 
class TrainingTypeTest {
 
    // TrainingType has no getters, so fields are read with reflection
    private Object readField(TrainingType target, String fieldName) throws Exception {
        Field field = TrainingType.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        return field.get(target);
    }
 
    @Test
    void constructor_setsTrainingTypeName() throws Exception {
        TrainingType type = new TrainingType("Cardio");
 
        assertEquals("Cardio", readField(type, "trainingTypeName"));
    }
 
    @Test
    void newTrainingType_hasNoId() throws Exception {
        TrainingType type = new TrainingType("Cardio");
 
        assertNull(readField(type, "id"));
    }
 
    @Test
    void newTrainingType_hasEmptyTrainerAndTrainingLists() throws Exception {
        TrainingType type = new TrainingType("Cardio");
 
        assertTrue(((List<?>) readField(type, "trainer")).isEmpty());
        assertTrue(((List<?>) readField(type, "training")).isEmpty());
    }
}
 
