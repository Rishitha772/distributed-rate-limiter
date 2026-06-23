import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class SlidingWindowLimiter {

    private int limit;
    private long windowSize;

    private HashMap<String, Queue<Long>> requests;

    private int totalRequests = 0;
    private int allowedRequests = 0;
    private int blockedRequests = 0;

    public SlidingWindowLimiter(int limit,
                                long windowSize) {

        this.limit = limit;
        this.windowSize = windowSize;

        this.requests = new HashMap<>();
    }

    public boolean allowRequest(String userId) {

        totalRequests++;

        long currentTime =
                System.currentTimeMillis();

        requests.putIfAbsent(
                userId,
                new LinkedList<>());

        Queue<Long> queue =
                requests.get(userId);

        while (!queue.isEmpty()
                &&
                currentTime -
                queue.peek()
                > windowSize) {

            queue.poll();
        }

        if (queue.size() < limit) {

            queue.offer(currentTime);

            allowedRequests++;

            return true;
        }

        blockedRequests++;

        return false;
    }

    public void displayStats() {

        System.out.println(
                "Total Requests: "
                + totalRequests);

        System.out.println(
                "Allowed Requests: "
                + allowedRequests);

        System.out.println(
                "Blocked Requests: "
                + blockedRequests);
    }

    public long getRetryAfter(String userId) {

    Queue<Long> queue =
            requests.get(userId);

    if (queue == null || queue.isEmpty()) {
        return 0;
    }

    long oldestRequest =
            queue.peek();

    long retryTime =
            windowSize -
            (System.currentTimeMillis()
            - oldestRequest);

    return retryTime / 1000;
}
}