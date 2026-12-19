package com.mycompany.GymApp.DTO.request.Training;

import org.junit.jupiter.api.Test;

import com.mycompany.GymApp.DTO.Requests.Training.ICriteria;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
 
class ICriteriaTest {
 
    // Simple stub, since an interface has no behavior of its own to test
    private record StubCriteria(String username, LocalDate fromDate, LocalDate toDate) implements ICriteria {
    }
 
    @Test
    void username_returnsConfiguredValue() {
        ICriteria criteria = new StubCriteria("john", LocalDate.of(2024, 1, 1), LocalDate.of(2024, 1, 31));
 
        assertEquals("john", criteria.username());
    }
 
    @Test
    void dates_returnConfiguredValues() {
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);
        ICriteria criteria = new StubCriteria("john", from, to);
 
        assertEquals(from, criteria.fromDate());
        assertEquals(to, criteria.toDate());
    }
 
    @Test
    void implementation_allowsNullValues() {
        ICriteria criteria = new StubCriteria(null, null, null);
 
        assertNull(criteria.username());
        assertNull(criteria.fromDate());
        assertNull(criteria.toDate());
    }
}
 