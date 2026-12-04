//  Тема	K	 M	  Unsafe-операция	T	    I	      Эталон
//  taxi	3	 10	      rides++	    4	 100_000	  400_000
//   Пул	  Диапазон N	  S	    Метрика на сегменте
// fixed(4)	   50_000	      4	       число простых

package org.example;

import java.util.ArrayList;
import java.util.List;

public class Part1_Threads {
    public static void run() {
        List<String> lines = generateLines(3, 10, "taxi");
        lines.forEach(System.out::println);
        System.out.println("--- Часть 1 завершена ---\n");
    }

    // Вынесено для тестируемости
    public static List<String> generateLines(int k, int m, String theme) {
        List<String> result = new java.util.concurrent.CopyOnWriteArrayList<>();
        Thread[] threads = new Thread[k];

        for (int i = 0; i < k; i++) {
            final int threadId = i;
            threads[i] = new Thread(() -> {
                for (int j = 0; j < m; j++) {
                    result.add(theme + "#" + threadId + "#" + j);
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return result;
    }
}