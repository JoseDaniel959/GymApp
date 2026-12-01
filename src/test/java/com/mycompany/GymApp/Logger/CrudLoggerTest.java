package com.mycompany.GymApp.Logger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CrudLoggerTest {

    // Collects log records so the tests can inspect them
    private static class ListHandler extends Handler {
        final List<LogRecord> records = new ArrayList<>();

        @Override
        public void publish(LogRecord record) {
            records.add(record);
        }

        @Override
        public void flush() {
        }

        @Override
        public void close() {
        }
    }

    private final String ownerName = CrudLoggerTest.class.getName();
    private Logger julLogger;
    private ListHandler handler;
    private CrudLogger crudLogger;

    @BeforeEach
    void setUp() {
        julLogger = Logger.getLogger(ownerName);
        handler = new ListHandler();
        julLogger.addHandler(handler);
        crudLogger = CrudLogger.of(CrudLoggerTest.class);
    }

    @AfterEach
    void tearDown() {
        julLogger.removeHandler(handler);
    }

    @Test
    void created_logsInfoMessageWithId() {
        crudLogger.created(5L);

        assertEquals(1, handler.records.size());
        assertEquals(Level.INFO, handler.records.get(0).getLevel());
        assertEquals(ownerName + " created: id=5", handler.records.get(0).getMessage());
    }

    @Test
    void notFound_logsWarningWithOperationAndId() {
        crudLogger.notFound("update", 7L);

        assertEquals(1, handler.records.size());
        assertEquals(Level.WARNING, handler.records.get(0).getLevel());
        assertEquals(ownerName + " not found for update: id=7", handler.records.get(0).getMessage());
    }

    @Test
    void exceptionMessage_logsWarningWithExceptionMessage() {
        crudLogger.exceptionMessage(new RuntimeException("Something failed"));

        assertEquals(1, handler.records.size());
        assertEquals(Level.WARNING, handler.records.get(0).getLevel());
        assertEquals("Something failed", handler.records.get(0).getMessage());
    }
}