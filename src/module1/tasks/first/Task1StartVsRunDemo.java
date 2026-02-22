package module1.tasks.first;

import module1.utils.LoggingUtils;
import module1.utils.ThreadSafeSleepUtils;

public class Task1StartVsRunDemo {
    static void main(String[] args) {
        Thread runnableThread = new Thread(new MyRunnableTask(), "custom-runnable-thread");
        Thread customThread = new MyCustomThread("custom-thread");
        Thread lambaThread = new Thread(() -> {
            LoggingUtils.log("Hello from lambda Thread!!!Current state is: %s. Goes sleep...".formatted(Thread.currentThread().getState()));
            ThreadSafeSleepUtils.safeSleepWithoutThrow(500);
            LoggingUtils.log("Current state after sleep is: %s.".formatted(Thread.currentThread().getState()));
        }, "custom-lamba-thread");

        LoggingUtils.log("Current state before runnable thread starting: " + runnableThread.getState());
        LoggingUtils.log("Current state before custom thread starting: " + customThread.getState());
        LoggingUtils.log("Current state before lambda thread starting: " + lambaThread.getState());
        runnableThread.start();
        lambaThread.start();
        customThread.start();

        //
//        runnableThread.run();
//        customThread.run();
//        lambaThread.run();

        ThreadSafeSleepUtils.safeSleepWithoutThrow(300);
//        try{
//            customThread.join();
//            runnableThread.join();
//            lambaThread.join();
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
        LoggingUtils.log("Current state runnable thread after execute: " + runnableThread.getState());
        LoggingUtils.log("Current state custom thread after execute: " + customThread.getState());
        LoggingUtils.log("Current state lambda thread after execute: " + lambaThread.getState());
    }
}
