package datetime_format;
import java.time.*;
import java.time.format.DateTimeFormatter;
public class DateTime_Format {

	public static void main(String[] args) {
		LocalDateTime dt=LocalDateTime.now();
		
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss a");
		
		System.out.println("Date and Time : "+dt.format(f));

	}

}
