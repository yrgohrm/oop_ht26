import java.io.*;
import java.nio.file.*;

public class StreamEx2 {
    void main() throws IOException {
        int sum = Files.walk(Path.of("."))
                .filter(path -> Files.isRegularFile(path) && Files.isReadable(path))
                .mapToInt(path -> countLetters(path, 'a'))
                .sum();
        System.out.println(sum);
    }

    private static int countLetters(Path path, char charToCount) {
        try (var lines = Files.lines(path)) {
            return lines.mapToInt(line -> countCharacters(line, charToCount)).sum();
        } catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }
    }

    private static int countCharacters(String line, char charToCount) {
        // int count = 0;
        // for (char ch : line.toCharArray()) {
        //     if (ch == charToCount) {
        //         count++;
        //     }
        // }
        // return count;

        return (int) line.chars().filter(ch -> ch == charToCount).count();
    }
}
