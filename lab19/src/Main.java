import java.time.*;
import java.time.format.DateTimeFormatter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // from java.time package
        // implements temporal.Temporal
        LocalDate appointmentDate =
                LocalDate.of(
                        2026,
                        6,20
                );
        System.out.println(
                "Appoinment date "+appointmentDate
        );
        // from java.time package
        // LocalTime is immutable, cannot be changed
        LocalTime appoinmentTime =
                LocalTime.of(
                        14,
                        30
                );
        System.out.println("Apppoiment time "+appoinmentTime);

        // Combine it
        LocalDateTime appoiment = LocalDateTime.of(appointmentDate,appoinmentTime);

        // TO FORMAT THE DATE , DateFormatter

        // java.time.format
        // Create the formatter
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        // Format it
        String formatted = appoiment.format(formatter);
        System.out.println("Formatted appoinment "+formatted);

        LocalTime start = LocalTime.of(14,30);
        LocalTime end = LocalTime.of(15,45);

        Duration duration = Duration.between(
                start, end
        );
        System.out.println(
                "Duration "+ duration.toMinutes()+ " minutes"
        );

        LocalDate today = LocalDate.now();

        Period period = Period.between(today, appointmentDate);
        System.out.println("Days until appoinment: "+period.getDays());

        LocalDate reminderDate = appointmentDate.minusDays(1);
        System.out.println("ReminderDate: "+reminderDate);

        // Date time from a given UNIX Timestamp / Epoch
        long epochSeconds = 1715694240L;
        // Epoch related
        Instant instant = Instant.ofEpochSecond(epochSeconds);
        LocalDateTime dateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
        System.out.println(dateTime);

        new Date
    }
}