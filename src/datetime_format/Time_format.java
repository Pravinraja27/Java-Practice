package datetime_format;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Time_format {

    public static void main(String[] args) {

        LocalTime time = LocalTime.now();

        DateTimeFormatter f1 = DateTimeFormatter.ofPattern("HH:mm:ss");
        DateTimeFormatter f2 = DateTimeFormatter.ofPattern("hh:mm:ss a");
        DateTimeFormatter f3 = DateTimeFormatter.ofPattern("HH:mm");
        DateTimeFormatter f4 = DateTimeFormatter.ofPattern("hh:mm a");
        DateTimeFormatter f5 = DateTimeFormatter.ofPattern("hh:mm:ss");

        System.out.println("Format 1: " + time.format(f1));
        System.out.println("Format 2: " + time.format(f2));
        System.out.println("Format 3: " + time.format(f3));
        System.out.println("Format 4: " + time.format(f4));
        System.out.println("Format 5: " + time.format(f5));
    }
}
