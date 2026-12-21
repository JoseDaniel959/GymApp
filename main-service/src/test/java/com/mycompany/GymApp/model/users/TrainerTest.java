package com.mycompany.GymApp.model.users;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.Test;

import com.mycompany.GymApp.model.TrainingType;

class TrainerTest {

    @Test
    void constructor_setsSpecializationAndUser() {
        User user = mock(User.class);
        TrainingType specialization = mock(TrainingType.class);

        Trainer trainer = new Trainer(specialization, user);

        assertSame(specialization, trainer.getSpecialization());
        assertSame(user, trainer.getUser());
    }

    @Test
    void newTrainer_hasNoIdAndEmptyLists() {
        Trainer trainer = new Trainer(mock(TrainingType.class), mock(User.class));

        assertNull(trainer.getId());
        assertTrue(trainer.getTrainees().isEmpty());
        assertTrue(trainer.getTrainings().isEmpty());
    }

    @Test
    void toString_containsIdUserAndSpecialization() {
        Trainer trainer = new Trainer(mock(TrainingType.class), mock(User.class));
        trainer.setId(1L);

        String result = trainer.toString();

        assertTrue(result.startsWith("Trainer [id=1, user="));
        assertTrue(result.contains("specialization="));
    }
}