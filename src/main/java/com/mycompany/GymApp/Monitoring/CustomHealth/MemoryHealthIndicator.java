package com.mycompany.GymApp.Monitoring.CustomHealth;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class MemoryHealthIndicator implements HealthIndicator {

    private static final double MAX_USED_RATIO = 0.90;

    @Override
    public Health health() {
        Runtime rt = Runtime.getRuntime();
        long used = rt.totalMemory() - rt.freeMemory();
        double ratio = (double) used / rt.maxMemory();

        Health.Builder builder = ratio < MAX_USED_RATIO ? Health.up() : Health.down();
        return builder
                .withDetail("usedMb", used / (1024 * 1024))
                .withDetail("maxMb", rt.maxMemory() / (1024 * 1024))
                .withDetail("usedPercent", Math.round(ratio * 100))
                .build();
    }
}