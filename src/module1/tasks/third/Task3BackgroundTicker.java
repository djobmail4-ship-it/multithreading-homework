package module1.tasks.third;

import module1.utils.LoggingUtils;
import module1.utils.ThreadSafeSleepUtils;

public class Task3BackgroundTicker {
    private static class BackgroundDaemon {
        public static void startDaemon(String daemonName, int iterationInterval) {
            var daemon = new Thread(() -> {
                for (int i = 0; i < 100; i++) {
                    LoggingUtils.log("Daemon tick. Iteration: " + i);
                    ThreadSafeSleepUtils.safeSleepWithoutThrow(iterationInterval);
                }
            }, daemonName);
            daemon.setDaemon(true);
            daemon.start();
        }
    }

    static void main(String[] args) {
        int iterationInterval = 200;
        Thread t1 = new Thread(() -> {
            for (int i  = 0; i < 10; i++) {
                LoggingUtils.log("Tick from user worker. Iteration: " + i);
                ThreadSafeSleepUtils.safeSleepWithoutThrow(200);
            }
        }, "user-worker-1");

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                LoggingUtils.log("Tick from user worker. Iteration: " + i);
                ThreadSafeSleepUtils.safeSleepWithoutThrow(200);
            }
        }, "user-worker-2");
        BackgroundDaemon.startDaemon("daemon-worker", iterationInterval);
        t1.start();
        t2.start();

        ThreadSafeSleepUtils.safeSleepWithoutThrow(1000);

        joinQuietly(t1);
        joinQuietly(t2);
        LoggingUtils.log("Main done...");
    }

    private static void joinQuietly(Thread t) {
        try {
            t.join();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }
}
