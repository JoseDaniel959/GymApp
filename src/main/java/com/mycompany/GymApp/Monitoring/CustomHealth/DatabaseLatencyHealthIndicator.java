package com.mycompany.GymApp.Monitoring.CustomHealth;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseLatencyHealthIndicator implements HealthIndicator {

    private static final long SLOW_MS = 500;
    private final JdbcTemplate jdbc;

    public DatabaseLatencyHealthIndicator(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public Health health() {
        long start = System.nanoTime();
        try {
            jdbc.queryForObject("select 1", Integer.class);
            long ms = (System.nanoTime() - start) / 1_000_000;
            Health.Builder builder = ms > SLOW_MS ? Health.status("SLOW") : Health.up();
            return builder.withDetail("responseTimeMs", ms).build();
        } catch (Exception e) {
            return Health.down(e).build();
        }
    }
}