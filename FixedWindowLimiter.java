import java.util.HashMap;

public class FixedWindowLimiter {

    private int limit;

    private long windowSize;

    private HashMap<String, RequestInfo> requests;

    public FixedWindowLimiter(int limit, long windowSize) {

        this.limit = limit;

        this.windowSize = windowSize;

        this.requests = new HashMap<>();
    }

    public boolean allowRequest(String userId) {

    long currentTime = System.currentTimeMillis();

    if (!requests.containsKey(userId)) {

        requests.put(userId, new RequestInfo(1, currentTime));

        return true;
    }

    RequestInfo info = requests.get(userId);

    if (currentTime - info.windowStart > windowSize) {

        info.count = 1;

        info.windowStart = currentTime;

        return true;
    }

    if (info.count < limit) {

        info.count++;

        return true;
    }

    return false;
}
}
