package com.mycompany.GymApp.Logger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class CrudLoggerTest {

    /** Dummy class used as the "owner" of the logger. */
    static class DummyEntity { }

    /** Handler that simply keeps every record in memory. */
    private static class ListHandler extends Handler {
        final List<LogRecord> records = new ArrayList<>();

        @Override
        public void publish(LogRecord record) {
            records.add(record);
        }

        @Override
        public void flush() { }

        @Override
        public void close() { }
    }

    private static final String ENTITY = DummyEntity.class.getName();

    private Logger julLogger;
    private ListHandler handler;
    private Level originalLevel;
    private boolean originalUseParentHandlers;
    private CrudLogger crudLogger;

    @BeforeEach
    void setUp() {
        julLogger = Logger.getLogger(ENTITY);
        originalLevel = julLogger.getLevel();
        originalUseParentHandlers = julLogger.getUseParentHandlers();

        handler = new ListHandler();
        handler.setLevel(Level.ALL);

        julLogger.setLevel(Level.ALL);
        julLogger.setUseParentHandlers(false); // keep console clean during tests
        julLogger.addHandler(handler);

        crudLogger = CrudLogger.of(DummyEntity.class);
    }

    @AfterEach
    void tearDown() {
        julLogger.removeHandler(handler);
        julLogger.setLevel(originalLevel);
        julLogger.setUseParentHandlers(originalUseParentHandlers);
    }

    private LogRecord singleRecord() {
        assertEquals(1, handler.records.size(), "Expected exactly one log record");
        return handler.records.get(0);
    }

    // ---------- factory ----------

    @Test
    void of_returnsNonNullInstance() {
        assertNotNull(CrudLogger.of(DummyEntity.class));
    }

    @Test
    void of_nullOwner_throwsNullPointerException() {
        assertThrows(NullPointerException.class, () -> CrudLogger.of(null));
    }

    // ---------- INFO methods ----------

    @Test
    void selected_logsInfoMessageWithId() {
        crudLogger.selected(1L);

        LogRecord record = singleRecord();
        assertEquals(Level.INFO, record.getLevel());
        assertEquals(ENTITY + " selected: id=1", record.getMessage());
    }

    @Test
    void created_logsInfoMessageWithId() {
        crudLogger.created(2L);

        LogRecord record = singleRecord();
        assertEquals(Level.INFO, record.getLevel());
        assertEquals(ENTITY + " created: id=2", record.getMessage());
    }

    @Test
    void updated_logsInfoMessageWithId() {
        crudLogger.updated(3L);

        LogRecord record = singleRecord();
        assertEquals(Level.INFO, record.getLevel());
        assertEquals(ENTITY + " updated: id=3", record.getMessage());
    }

    @Test
    void deleted_logsInfoMessageWithId() {
        crudLogger.deleted(4L);

        LogRecord record = singleRecord();
        assertEquals(Level.INFO, record.getLevel());
        assertEquals(ENTITY + " deleted: id=4", record.getMessage());
    }

    @ParameterizedTest
    @NullSource
    void infoMethods_nullId_logsNullLiteral(Long id) {
        List<Consumer<Long>> actions = List.of(
                crudLogger::selected, crudLogger::created,
                crudLogger::updated, crudLogger::deleted);
        String[] verbs = {"selected", "created", "updated", "deleted"};

        for (int i = 0; i < actions.size(); i++) {
            handler.records.clear();
            actions.get(i).accept(id);
            assertEquals(ENTITY + " " + verbs[i] + ": id=null", singleRecord().getMessage());
        }
    }

    @ParameterizedTest
    @ValueSource(longs = {0L, -1L, Long.MAX_VALUE, Long.MIN_VALUE})
    void created_edgeCaseIds_areFormattedCorrectly(long id) {
        crudLogger.created(id);

        assertEquals(ENTITY + " created: id=" + id, singleRecord().getMessage());
    }

    // ---------- WARNING methods ----------

    @Test
    void notFound_logsWarningWithOperationAndId() {
        crudLogger.notFound("update", 10L);

        LogRecord record = singleRecord();
        assertEquals(Level.WARNING, record.getLevel());
        assertEquals(ENTITY + " not found for update: id=10", record.getMessage());
    }

    @Test
    void notFound_nullArguments_logsNullLiterals() {
        crudLogger.notFound(null, null);

        assertEquals(ENTITY + " not found for null: id=null", singleRecord().getMessage());
    }

    @Test
    void exceptionMessage_logsWarningWithExceptionMessage() {
        crudLogger.exceptionMessage(new IllegalStateException("boom"));

        LogRecord record = singleRecord();
        assertEquals(Level.WARNING, record.getLevel());
        assertEquals("boom", record.getMessage());
    }

    @Test
    void exceptionMessage_exceptionWithoutMessage_logsNullMessage() {
        crudLogger.exceptionMessage(new RuntimeException());

        LogRecord record = singleRecord();
        assertEquals(Level.WARNING, record.getLevel());
        assertNull(record.getMessage());
    }

    @Test
    void exceptionMessage_nullException_throwsNullPointerException() {
        // The supplier is evaluated eagerly when WARNING is loggable, so e.getMessage() fails
        assertThrows(NullPointerException.class, () -> crudLogger.exceptionMessage(null));
    }

    // ---------- logger behaviour ----------

    @Test
    void usesLoggerNamedAfterOwnerClass() {
        crudLogger.created(1L);

        assertEquals(ENTITY, singleRecord().getLoggerName());
    }

    @Test
    void messageSupplier_isNotEvaluatedWhenLevelIsDisabled() {
        julLogger.setLevel(Level.OFF);

        crudLogger.selected(1L);
        crudLogger.notFound("select", 1L);
        // exceptionMessage(null) would throw NPE if the supplier were evaluated
        crudLogger.exceptionMessage(null);

        assertTrue(handler.records.isEmpty());
    }

    @Test
    void infoMessages_areSuppressedWhenLevelIsWarning() {
        julLogger.setLevel(Level.WARNING);

        crudLogger.created(1L);
        crudLogger.notFound("delete", 1L);

        LogRecord record = singleRecord();
        assertEquals(Level.WARNING, record.getLevel());
    }

    @Test
    void differentOwners_produceDifferentLoggerNames() {
        class OtherEntity { }
        Logger otherJul = Logger.getLogger(OtherEntity.class.getName());
        ListHandler otherHandler = new ListHandler();
        otherHandler.setLevel(Level.ALL);
        otherJul.setLevel(Level.ALL);
        otherJul.setUseParentHandlers(false);
        otherJul.addHandler(otherHandler);

        try {
            CrudLogger.of(OtherEntity.class).deleted(7L);

            assertEquals(1, otherHandler.records.size());
            assertEquals(OtherEntity.class.getName() + " deleted: id=7",
                    otherHandler.records.get(0).getMessage());
            assertTrue(handler.records.isEmpty(), "Other owner's logs must not reach this logger");
        } finally {
            otherJul.removeHandler(otherHandler);
        }
    }
}