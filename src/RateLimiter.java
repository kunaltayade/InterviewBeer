
import java.util.HashMap;
import java.util.Map;

public class RateLimiter {

    private final int maxRequests;
    private final int timeWindowSeconds;

    private final Map<String, Integer> userRequests = new HashMap<>();
    private final Map<String, Long> userWindowStart = new HashMap<>();

    public RateLimiter(int maxRequests, int timeWindowSeconds) {
        this.maxRequests = maxRequests;
        this.timeWindowSeconds = timeWindowSeconds;
    }

    public boolean allowRequest(String userId) {
        long now = System.currentTimeMillis();

        // If user has no window, start a new one
        if (!userWindowStart.containsKey(userId)) {
            userWindowStart.put(userId, now);
            userRequests.put(userId, 1);
            return true;
        }

        long windowStart = userWindowStart.get(userId);
        int requestCount = userRequests.get(userId);

        // If window is still active
        if (now - windowStart <= timeWindowSeconds * 1000L) {
            if (requestCount < maxRequests) {
                userRequests.put(userId, requestCount + 1);
                return true;
            } else {
                return false; // limit exceeded
            }
        } else {
            // Reset window
            userWindowStart.put(userId, now);
            userRequests.put(userId, 1);
            return true;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        RateLimiter limiter = new RateLimiter(3, 10); // max 3 requests per 10 seconds
        String user = "user1";

        for (int i = 1; i <= 5; i++) {
            boolean allowed = limiter.allowRequest(user);
            System.out.println("Request " + i + ": " + (allowed ? "Allowed" : "Blocked"));
            Thread.sleep(2000); // wait 2 seconds between requests
        }
    }
}
