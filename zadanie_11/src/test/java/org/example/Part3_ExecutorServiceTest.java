package org.example;

import org.junit.jupiter.api.Test;
import java.util.concurrent.ExecutionException;

import static org.junit.jupiter.api.Assertions.*;

class Part3_ExecutorServiceTest {

    @Test
    void testIsPrime() {
        assertFalse(Part3_ExecutorService.isPrime(1));
        assertTrue(Part3_ExecutorService.isPrime(2));
        assertTrue(Part3_ExecutorService.isPrime(17));
        assertFalse(Part3_ExecutorService.isPrime(15));
        assertFalse(Part3_ExecutorService.isPrime(100));
        assertTrue(Part3_ExecutorService.isPrime(9973));
    }

    @Test
    void testParallelAndSingleMatch() throws ExecutionException, InterruptedException {
        int n = 1000; // Небольшое N для быстрого теста
        int segments = 4;

        int parallelResult = Part3_ExecutorService.countPrimesParallel(n, segments);
        int singleResult = Part3_ExecutorService.countPrimesSingle(n);

        assertEquals(singleResult, parallelResult, "Результаты параллельного и однопоточного расчетов должны совпадать");
    }

    @Test
    void testEdgeCaseEmptyRange() throws ExecutionException, InterruptedException {
        // Если N=1, простых чисел нет
        int result = Part3_ExecutorService.countPrimesParallel(1, 4);
        assertEquals(0, result);
    }
}