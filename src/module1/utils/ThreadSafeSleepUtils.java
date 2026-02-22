package module1.utils;

public class ThreadSafeSleepUtils {
    public static void safeSleepWithoutThrow(int timeToSleep) {
        try {
            Thread.sleep(timeToSleep);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
