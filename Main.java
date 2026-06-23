public class Main {

    public static void main(String[] args) {

        SlidingWindowLimiter limiter =
                new SlidingWindowLimiter(
                        3,
                        10000);

        for (int i = 1; i <= 5; i++) {

            boolean allowed =
                    limiter.allowRequest(
                            "Rishitha");

            if (allowed) {

                System.out.println(
                        "Request "
                        + i
                        + " Allowed");

            } else {

                System.out.println(
                        "Blocked. Retry after "
                        + limiter.getRetryAfter(
                                "Rishitha")
                        + " seconds");
            }
        }

        limiter.displayStats();
    }
}