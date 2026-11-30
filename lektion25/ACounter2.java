import java.io.*;
import java.nio.file.*;

public class ACounter2 {

    void main() throws IOException {
        try (var pathStream = Files.list(Path.of("data"))) {
            int count = pathStream.mapToInt(ACounter2::countAs).sum();
            System.out.println(count);
        }
    }

    private static int countAs(Path path) {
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

    private static int countAs(String line) {
        int totalCount = 0;
        for (char ch : line.toCharArray()) {
            if (ch == 'a' || ch == 'A') {
                totalCount++;
            }
        }
        return totalCount;
    }
}
