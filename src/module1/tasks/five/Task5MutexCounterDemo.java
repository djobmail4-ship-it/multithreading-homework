package module1.tasks.five;

import java.util.ArrayList;
import java.util.List;

public class Task5MutexCounterDemo {
    private interface Counter {
        void increment();
        int getValue();
    }

    public static class SynchronizedCounter implements Counter {
        private int value;
        @Override
        public synchronized void increment() {
            value++;
        }

        @Override
        public int getValue() {
            return value;
        }
    }

    public static class UnsafeCounter implements Counter {
        private int value;
        @Override
        public void increment() {
            value++;
        }

        @Override
        public int getValue() {
            return value;
        }
    }

    static void main(String[] args) {
        runRaceWithUnsafeCounter(8,100_000);
        runRaceWithSyncCounter(8,100_000);


    }

    private static void runRaceWithSyncCounter(int threads, int incrementsPerThread) {
        var counter = new SynchronizedCounter();
        List<Thread> list = new ArrayList<>();
        for (int i = 0; i < threads; i++) {
            Thread t =new Thread(()->{
                for (int j = 0; j < incrementsPerThread; j++) {
                    counter.increment();
                }
            });
            list.add(t);
        }

        list.forEach(Thread::start);
        list.forEach(Task5MutexCounterDemo::joinQuietly);

        int expected = threads * incrementsPerThread;
        System.out.println("SYNCHRONIZED- Expecxted: "+expected+". Actual: "+counter.getValue());
    }

    private static void runRaceWithUnsafeCounter(int threads, int incrementsPerThread) {
        var counter = new UnsafeCounter();
        List<Thread> list = new ArrayList<>();
        for (int i = 0; i < threads; i++) {
            Thread t =new Thread(()->{
                for (int j = 0; j < incrementsPerThread; j++) {
                        counter.increment();
                }
            });
            list.add(t);
        }

        list.forEach(Thread::start);
        list.forEach(Task5MutexCounterDemo::joinQuietly);

        int expected = threads * incrementsPerThread;
        System.out.println("UNSAFE-Expecxted: "+expected+". Actual: "+counter.getValue());
    }

    private static void joinQuietly(Thread thread) {
        try {
            thread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }
}
