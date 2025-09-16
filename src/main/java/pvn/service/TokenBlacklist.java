package pvn.service;

import org.springframework.stereotype.Component;
import java.util.HashSet;
import java.util.Set;

/**
 * Stores JWT tokens that have been invalidated via logout.
 * NOTE: This is in-memory and resets on app restart.
 */
@Component
public class TokenBlacklist {

    private Set<String> blacklist = new HashSet<>();

    public void blacklistToken(String token) {
        blacklist.add(token);
    }

    public boolean isTokenBlacklisted(String token) {
        return blacklist.contains(token);
    }
}