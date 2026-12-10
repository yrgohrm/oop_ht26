import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class ExRep48 {
    public static void main(String[] args) throws IOException {

        if (args.length != 1) {
            System.err.println("Must give a text file as argument!");
            System.exit(1);
        }

        Path file = Path.of(args[0]);

        if (!Files.isRegularFile(file)) {
            System.err.println("Must give a text file as argument!");
            System.exit(1);
        }

        // Map<Character, Set<String>> wordMap = new TreeMap<>();

        Map<Character, Set<String>> wordMap = Files.lines(file)
                .flatMap(line -> Arrays.stream(line.split("\\W")))
                .filter(w -> w.length() >= 4)
                .map(String::toLowerCase)
                .collect(Collectors.toMap(word -> Character.toUpperCase(word.charAt(0)),
                        word -> new TreeSet<>(Set.of(word)),
                        (s1, s2) -> {
                            s1.addAll(s2);
                            return s1;
                        }, TreeMap::new));

        /*
         * var lines = Files.readAllLines(file);
         * for (String line : lines) {
         * var words = line.split("\\W");
         * var wordsToKeep = Arrays.stream(words).filter(w -> w.length() >=
         * 4).map(String::toLowerCase).toList();
         * for (String word : wordsToKeep) {
         * Character key = word.charAt(0);
         * wordMap.computeIfAbsent(key, _ -> new TreeSet<>()).add(word);
         * }
         * }
         */

        for (var entry : wordMap.entrySet()) {
            System.out.println(Character.toUpperCase(entry.getKey()) + ": " + String.join(", ", entry.getValue()));
        }
    }
}
