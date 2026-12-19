
package com.mycompany.GymApp.service.Security;
 
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
 
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
 
@Service
public class TokenBlacklistService {
 
    private final Map<String, Date> revokedTokens = new ConcurrentHashMap<>();
 
    public void blacklist(String token, Date expiration) {
        revokedTokens.put(token, expiration);
    }
 
    public boolean isBlacklisted(String token) {
        Date expiration = revokedTokens.get(token);
        if (expiration == null) {
            return false;
        }
        if (expiration.before(new Date())) {
            revokedTokens.remove(token); 
            return false;
        }
        return true;
    }
 
    @Scheduled(fixedRate = 10 * 60 * 1000)
    public void purgeExpired() {
        Date now = new Date();
        revokedTokens.entrySet().removeIf(e -> e.getValue().before(now));
    }
}
 