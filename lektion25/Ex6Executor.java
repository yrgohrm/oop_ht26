import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Which starting number below LIMIT produces the longest Collatz sequence?
 * The range is split into chunks, each chunk is a Callable submitted to a
 * fixed thread pool. We run with 1 thread and then with all cores to compare.
 */
public class Ex6Executor {
    static final int LIMIT = 20_000_000;
    static final int CHUNK = 500_000;

    record Result(long start, int steps) {}

    static int collatzSteps(long n) {
        int steps = 0;
        while (n != 1) {
            n = (n % 2 == 0) ? n / 2 : 3 * n + 1;
            steps++;
        }
        return steps;
    }

    static Result bestInRange(int from, int to) {
        long best = from;
        int bestSteps = 0;
        for (int i = from; i < to; i++) {
            int s = collatzSteps(i);
            if (s > bestSteps) {
                bestSteps = s;
                best = i;
            }
        }
        System.out.printf("  [%s] done %,d - %,d%n", Thread.currentThread().getName(), from, to);
        return new Result(best, bestSteps);
    }

    static void run(int threads) throws InterruptedException, ExecutionException {
        System.out.println("=== " + threads + " thread(s) ===");
        long t0 = System.nanoTime();

        ExecutorService pool = Executors.newFixedThreadPool(threads);
        try {
            List<Future<Result>> futures = new ArrayList<>();
            for (int from = 1; from < LIMIT; from += CHUNK) {
                final int start = from;
                final int end = Math.min(from + CHUNK, LIMIT);
                futures.add(pool.submit(() -> bestInRange(start, end)));
            }

            Result best = new Result(1, 0);
            for (Future<Result> f : futures) {
                Result r = f.get(); // blocks until that chunk is finished
                if (r.steps() > best.steps()) {
                    best = r;
                }
            }

            long ms = (System.nanoTime() - t0) / 1_000_000;
            System.out.printf("Longest chain below %,d: start=%,d, %d steps (%d ms)%n%n",
                    LIMIT, best.start(), best.steps(), ms);
        } finally {
            pool.shutdown();
        }
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        int cores = Runtime.getRuntime().availableProcessors();
        run(1);
        run(cores/2);
        run(12);
        run(cores);
    }
}
