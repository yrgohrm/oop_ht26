import java.time.*;
import java.time.format.*;
import java.util.*;

public class Ex4Format2 {
    public static void main(String[] args) {
        try (var scanner = new Scanner(System.in)) {

            String someDateText = scanner.nextLine();
    
            LocalDateTime ldt = LocalDateTime.parse(someDateText, DateTimeFormatter.ISO_DATE_TIME);
    
            DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("hh:mm dd/MM -yy");
    
            String output = ldt.format(outputFormat);
            
            System.out.println(output);
        }
    }
}
