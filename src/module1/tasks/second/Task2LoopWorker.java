package module1.tasks.second;

import module1.utils.LoggingUtils;
import module1.utils.ThreadSafeSleepUtils;

public class Task2LoopWorker {
    private static class LoopWorker extends Thread {

        private int counter = 0;

        public LoopWorker(String name) {
            super(name);
        }

        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                LoggingUtils.log("Counter - %s. Current state - %s".formatted(counter, Thread.currentThread().getState()));
                counter++;
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    LoggingUtils.log("Catch interrupt during sleep");
                    Thread.currentThread().interrupt();
                }
            }
            LoggingUtils.log("LoopWorker ended work");
        }

        public void stopAsync() {
            LoggingUtils.log("stop async method. Current state: " + this.getState());
            this.interrupt();
        }
    }

    static void main(String[] args) {
        LoggingUtils.log("main started");
        LoopWorker loopWorker = new LoopWorker("loop-worker");

        LoggingUtils.log("loopWorker state is: " + loopWorker.getState());

        loopWorker.start();
        ThreadSafeSleepUtils.safeSleepWithoutThrow(2000);

        loopWorker.stopAsync();
        LoggingUtils.log("loopWorker state is: " + loopWorker.getState());
        LoggingUtils.log("Main is done...");
    }
}
