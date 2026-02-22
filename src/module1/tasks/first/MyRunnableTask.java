package module1.tasks.first;

import module1.utils.LoggingUtils;
import module1.utils.ThreadSafeSleepUtils;

public class MyRunnableTask implements Runnable {
    @Override
    public void run() {
        LoggingUtils.log("Hello from runnable Thread!!! Current state is: %s. Goes sleep...".formatted(Thread.currentThread().getState()));
        ThreadSafeSleepUtils.safeSleepWithoutThrow(500);
        LoggingUtils.log("Current state after sleep is: %s.".formatted(Thread.currentThread().getState()));

    }
}
