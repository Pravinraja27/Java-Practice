package datetime_format;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class Date_format {

    public static void main(String[] args) {

        LocalDate date=LocalDate.now();
        LocalTime time=LocalTime.now();

        DateTimeFormatter f1=DateTimeFormatter.ofPattern("dd-MM-yyyy");
        DateTimeFormatter f2=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter f3=DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter f4=DateTimeFormatter.ofPattern("dd-MMM-yyyy");
        DateTimeFormatter f5=DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy");
        DateTimeFormatter t1=DateTimeFormatter.ofPattern("HH:mm a");

        System.out.println("Format 1: " + date.format(f1));
        System.out.println("Format 2: " + date.format(f2));
        System.out.println("Format 3: " + date.format(f3));
        System.out.println("Format 4: " + date.format(f4));
        System.out.println("Format 5: " + date.format(f5));
        System.out.println("Format 1: " + time.format(t1));
    }
}

