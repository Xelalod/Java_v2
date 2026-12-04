package org.example;

import java.util.concurrent.atomic.AtomicInteger;

public class Part2_RaceCondition {
    public static void run() throws InterruptedException {
        int T = 4;
        int I = 100_000;

        System.out.println("Unsafe результат: " + countUnsafe(T, I) + " (Ожидалось: " + (T * I) + ")");
        System.out.println("Synchronized результат: " + countSynchronized(T, I));
        System.out.println("AtomicInteger результат: " + countAtomic(T, I));
        System.out.println("--- Часть 2 завершена ---\n");
    }

    public static int countUnsafe(int threadsCount, int iterations) throws InterruptedException {
        int[] counter = {0};
        Thread[] threads = new Thread[threadsCount];
        for (int i = 0; i < threadsCount; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < iterations; j++) counter[0]++;
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
        return counter[0];
    }

    public static int countSynchronized(int threadsCount, int iterations) throws InterruptedException {
        int[] counter = {0};
        Object lock = new Object();
        Thread[] threads = new Thread[threadsCount];
        for (int i = 0; i < threadsCount; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < iterations; j++) {
                    synchronized (lock) {
                        counter[0]++;
                    }
                }
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
        return counter[0];
    }

    public static int countAtomic(int threadsCount, int iterations) throws InterruptedException {
        AtomicInteger counter = new AtomicInteger(0);
        Thread[] threads = new Thread[threadsCount];
        for (int i = 0; i < threadsCount; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < iterations; j++) counter.incrementAndGet();
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
        return counter.get();
    }
}