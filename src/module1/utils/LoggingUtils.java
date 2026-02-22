package module1.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggingUtils {
    public static void log(String message) {
        String dateTime = LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME);
        System.out.printf("[%s]-[thread:%s]: " + message+"\n", dateTime, Thread.currentThread().getName() );
    }
}
