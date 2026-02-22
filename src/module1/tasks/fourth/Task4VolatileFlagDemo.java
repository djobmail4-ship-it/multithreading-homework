package module1.tasks.fourth;

import module1.utils.LoggingUtils;
import module1.utils.ThreadSafeSleepUtils;


public class Task4VolatileFlagDemo {
    private static class CustomThread extends Thread {
        private volatile boolean running = true;

        public CustomThread(String name) {
            super(name);
        }

        @Override
        public void run() {
            while (running) {
                //busy loop
//                LoggingUtils.log("working hard");// логгер под капотом  используетSystem.out - а его методы помечены как syncronzed и поэтому неволатильный флаг все равно виден
            }
            LoggingUtils.log("Ok, Im stopping");
        }

        public void stopCustom() {
            running = false;
        }
    }

    static void main(String[] args) {
        CustomThread t = new CustomThread("custom-hard-worker");
        t.start();
        ThreadSafeSleepUtils.safeSleepWithoutThrow(2000);
        LoggingUtils.log("main request to stop working so hard");
        t.stopCustom();
    }
}
