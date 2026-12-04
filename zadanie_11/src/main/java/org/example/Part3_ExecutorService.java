package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Part3_ExecutorService {
    public static void run() throws ExecutionException, InterruptedException {
        int N = 50_000;
        int S = 4;
        int totalPrimes = countPrimesParallel(N, S);
        int reference = countPrimesSingle(N);

        System.out.println("Многопоточный результат: " + totalPrimes);
        System.out.println("Эталон (однопоточный): " + reference);
        System.out.println("Совпадает: " + (totalPrimes == reference));
        System.out.println("--- Часть 3 завершена ---\n");
    }

    public static int countPrimesParallel(int n, int segments) throws ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(segments);
        List<Future<Integer>> futures = new ArrayList<>();
        int segmentSize = n / segments;

        for (int i = 0; i < segments; i++) {
            int start = i * segmentSize + 1;
            int end = (i == segments - 1) ? n : (i + 1) * segmentSize;

            Callable<Integer> task = () -> {
                int count = 0;
                for (int num = start; num <= end; num++) {
                    if (isPrime(num)) count++;
                }
                return count;
            };
            futures.add(executor.submit(task));
        }

        int total = 0;
        for (Future<Integer> f : futures) {
            total += f.get();
        }
        executor.shutdown();
        return total;
    }

    public static int countPrimesSingle(int n) {
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (isPrime(i)) count++;
        }
        return count;
    }

    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) return false;
        }
        return true;
    }
}