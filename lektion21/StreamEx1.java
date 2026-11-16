import java.util.*;

public class StreamEx1 {
    void main() {
        record Person(String name) {
        }

        var names = List.of("Hampus", "Kalle", "Nisse", "Lena");

        var people = names.stream()
                .filter(s -> s.endsWith("e"))
                .map(Person::new)
                .toList();

        System.out.println(people);
    }
}
