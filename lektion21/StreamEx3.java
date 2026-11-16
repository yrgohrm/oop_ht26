import java.util.random.*;
import java.util.stream.*;

public class StreamEx3 {
    void main() {
        Stream.iterate(1, s -> s + s).limit(5).forEach(System.out::println);
    
        System.out.println();

        Stream.generate(() -> RandomGenerator.getDefault().nextInt(0, 10))
            // .anyMatch(n -> n == 5)
            .limit(10)
            .forEach(System.out::println);
    
    }
}
