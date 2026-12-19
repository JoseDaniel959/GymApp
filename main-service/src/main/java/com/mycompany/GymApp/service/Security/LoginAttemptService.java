package com.mycompany.GymApp.service.Security;

import java.time.Duration;
import java.time.Instant;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class LoginAttemptService {

    private static final int MAX_FAILED_ATTEMPTS = 3;
    private static final Duration BLOCK_DURATION = Duration.ofMinutes(5);

    private record Attempt(int failures, Instant blockedUntil) {
    }

    private final Map<String, Attempt> attempts = new ConcurrentHashMap<>();

    public boolean isBlocked(String username) {
        String key = normalize(username);
        Attempt attempt = attempts.get(key);
        if (attempt == null || attempt.blockedUntil() == null) {
            return false;
        }
        if (Instant.now().isAfter(attempt.blockedUntil())) {
            attempts.remove(key); 
            return false;
        }
        return true;
    }

    public void recordFailure(String username) {
        attempts.compute(normalize(username), (key, current) -> {
            int failures = (current == null ? 0 : current.failures()) + 1;
            Instant blockedUntil = failures >= MAX_FAILED_ATTEMPTS
                    ? Instant.now().plus(BLOCK_DURATION)
                    : null;
            return new Attempt(failures, blockedUntil);
        });
    }

    public void recordSuccess(String username) {
        attempts.remove(normalize(username));
    }

    public long remainingBlockSeconds(String username) {
        Attempt attempt = attempts.get(normalize(username));
        if (attempt == null || attempt.blockedUntil() == null) {
            return 0;
        }
        return Math.max(0, Duration.between(Instant.now(), attempt.blockedUntil()).toSeconds());
    }

    @Scheduled(fixedRate = 10 * 60 * 1000)
    public void purgeExpired() {
        Instant now = Instant.now();
        attempts.entrySet().removeIf(e -> e.getValue().blockedUntil() != null
                && now.isAfter(e.getValue().blockedUntil()));
    }

    private String normalize(String username) {
        return username == null ? "" : username.toLowerCase(Locale.ROOT);
    }
}
