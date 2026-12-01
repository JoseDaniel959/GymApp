package com.mycompany.GymApp.model.users;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class UserTest {

    @Test
    void constructor_setsAllFields() {
        User user = new User("John", "Doe", "john.doe", "secret", true);

        assertEquals("John", user.getFirstName());
        assertEquals("Doe", user.getLastName());
        assertEquals("john.doe", user.getUsername());
        assertEquals("secret", user.getPassword());
        assertTrue(user.getIsActive());
    }

    @Test
    void newUser_hasNoId() {
        User user = new User("John", "Doe", "john.doe", "secret", true);

        assertNull(user.getId());
    }

    @Test
    void setters_updateValues() {
        User user = new User("John", "Doe", "john.doe", "secret", true);

        user.setId(1L);
        user.setFirstName("Jane");
        user.setLastName("Smith");
        user.setUsername("jane.smith");
        user.setPassword("newSecret");
        user.setIsActive(false);

        assertEquals(1L, user.getId());
        assertEquals("Jane", user.getFirstName());
        assertEquals("Smith", user.getLastName());
        assertEquals("jane.smith", user.getUsername());
        assertEquals("newSecret", user.getPassword());
        assertEquals(false, user.getIsActive());
    }
}