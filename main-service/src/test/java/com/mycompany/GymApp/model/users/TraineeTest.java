package com.mycompany.GymApp.model.users;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class TraineeTest {

    @Test
    void constructor_setsDateOfBirthAddressAndUser() {
        User user = mock(User.class);
        LocalDate dateOfBirth = LocalDate.of(1995, 5, 20);

        Trainee trainee = new Trainee(dateOfBirth, "123 Main St", user);

        assertEquals(dateOfBirth, trainee.getDateOfBith());
        assertEquals("123 Main St", trainee.getAddress());
        assertSame(user, trainee.getUser());
    }

    @Test
    void newTrainee_hasNoIdAndEmptyLists() {
        Trainee trainee = new Trainee(LocalDate.of(1995, 5, 20), "123 Main St", mock(User.class));

        assertNull(trainee.getId());
        assertTrue(trainee.getTrainers().isEmpty());
        assertTrue(trainee.getTrainings().isEmpty());
    }

    @Test
    void setters_updateValues() {
        Trainee trainee = new Trainee(LocalDate.of(1995, 5, 20), "123 Main St", mock(User.class));
        LocalDate newDate = LocalDate.of(2000, 1, 1);

        trainee.setId(1L);
        trainee.setAddress("456 Oak Ave");
        trainee.setDateOfBith(newDate);

        assertEquals(1L, trainee.getId());
        assertEquals("456 Oak Ave", trainee.getAddress());
        assertEquals(newDate, trainee.getDateOfBith());
    }
}