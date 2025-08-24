
    import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Dateformatting {
    public static void main(String[] args) {
        LocalDateTime dateTime = LocalDateTime.now();

        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedDateTime = dateTime.format(format);

        System.out.println("Formatted Date and Time: " + formattedDateTime);
    }
}

