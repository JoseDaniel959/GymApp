package com.mycompany.GymApp.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.mycompany.GymApp.model.users.Trainee;
import com.mycompany.GymApp.model.users.Trainer;

class TrainingTest {

    private final Trainee trainee = mock(Trainee.class);
    private final Trainer trainer = mock(Trainer.class);
    private final TrainingType trainingType = mock(TrainingType.class);
    private final LocalDate date = LocalDate.of(2024, 3, 15);

    @Test
    void constructor_setsAllFields() {
        Training training = new Training(trainee, trainer, "Morning Cardio", trainingType, date, 60L);

        assertSame(trainee, training.getTrainee());
        assertSame(trainer, training.getTrainer());
        assertEquals("Morning Cardio", training.getTrainingName());
        assertSame(trainingType, training.getTrainingType());
        assertEquals(date, training.getTrainingDate());
        assertEquals(60L, training.getTrainingDuration());
    }

    @Test
    void newTraining_hasNoId() {
        Training training = new Training(trainee, trainer, "Morning Cardio", trainingType, date, 60L);

        assertNull(training.getId());
    }

    @Test
    void toString_containsIdNameDateAndDuration() {
        Training training = new Training(trainee, trainer, "Morning Cardio", trainingType, date, 60L);
        training.setId(1L);

        String result = training.toString();

        assertTrue(result.startsWith("Training [id=1,"));
        assertTrue(result.contains("trainingName=Morning Cardio"));
        assertTrue(result.contains("trainingDate=2024-03-15"));
        assertTrue(result.contains("trainingDuration=60"));
    }
}