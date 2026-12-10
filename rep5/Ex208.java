import java.io.*;
import java.nio.file.*;

public class Ex208 {
    public static void main(String[] args) throws IOException {

        if (args.length != 1) {
            System.err.println("Only one argument can be given.");
            System.exit(1);
        }

        Path dir = Path.of(args[0]);

        if (!Files.isDirectory(dir)) {
            System.err.println("Must be a directory: " + dir);
            System.exit(1);
        }

        Files.walk(dir)
            .filter(path -> path.toString().toLowerCase().endsWith(".java"))
            .filter(Files::isRegularFile)
            .filter(Ex208::fileSize)
            .forEach(System.out::println);
    }

    private static boolean fileSize(Path path) {
        try {
            return Files.size(path) > 0;
        }
        catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }
    }
}
