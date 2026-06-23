public class TokenBucket {

    int tokens;

    long lastRefillTime;

    public TokenBucket(int tokens, long lastRefillTime) {

        this.tokens = tokens;

        this.lastRefillTime = lastRefillTime;
    }
}