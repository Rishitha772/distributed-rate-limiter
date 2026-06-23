import java.util.HashMap;

public class TokenBucketLimiter {

    private int capacity;

    private int refillRate;

    private HashMap<String, TokenBucket> buckets;

    public TokenBucketLimiter(int capacity,
                              int refillRate) {

        this.capacity = capacity;

        this.refillRate = refillRate;

        this.buckets = new HashMap<>();
    }

    public boolean allowRequest(String userId) {

    long currentTime =
            System.currentTimeMillis();

    if (!buckets.containsKey(userId)) {

        buckets.put(
                userId,
                new TokenBucket(
                        capacity,
                        currentTime));
    }

    TokenBucket bucket =
            buckets.get(userId);

    long secondsPassed =
            (currentTime -
             bucket.lastRefillTime)
             / 1000;

    if (secondsPassed > 0) {

        bucket.tokens =
                Math.min(
                        capacity,
                        bucket.tokens +
                        (int) secondsPassed *
                        refillRate);

        bucket.lastRefillTime =
                currentTime;
    }

    if (bucket.tokens > 0) {

        bucket.tokens--;

        return true;
    }

    return false;
}
}