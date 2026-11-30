import java.io.*;
import java.nio.file.*;
import java.util.concurrent.atomic.*;

public class ACounter {

    void main() throws IOException, InterruptedException {
        try (var pathStream = Files.list(Path.of("data"))) {
            var paths = pathStream.toList();

            var threads = new java.util.ArrayList<Thread>();

            final AtomicInteger totalCount = new AtomicInteger();
            for (Path path : paths) {
                var thread = Thread.ofVirtual().start(() -> {
                    totalCount.addAndGet(countAs(path));
                });
                threads.add(thread);
            }

            for (Thread thread : threads) {
                thread.join();
            }

            System.out.println(totalCount.get());
        }
    }

    private int countAs(Path path) {
        int totalCount = 0;
        try (var input = Files.newBufferedReader(path)) {
            String line;
            while ((line = input.readLine()) != null) {
                totalCount += countAs(line);
            }
            return totalCount;
        } catch (IOException ex) {
            System.err.println(ex.getMessage());
            return 0;
        }
    }

    private int countAs(String line) {
        int totalCount = 0;
        for (char ch : line.toCharArray()) {
            if (ch == 'a' || ch == 'A') {
                totalCount++;
            }
        }
        return totalCount;
    }
}
