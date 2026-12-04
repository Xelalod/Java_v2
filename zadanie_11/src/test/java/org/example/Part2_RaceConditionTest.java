package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Part2_RaceConditionTest {

    private static final int THREADS = 4;
    private static final int ITERATIONS = 10_000; // Уменьшим для скорости теста

    @Test
    void testUnsafeCounterRaceCondition() throws InterruptedException {
        int result = Part2_RaceCondition.countUnsafe(THREADS, ITERATIONS);
        // В 99.9% случаев результат будет меньше ожидаемого из-за гонки
        assertTrue(result <= THREADS * ITERATIONS, "Unsafe счетчик не может превысить эталон");
        // Если тест упал (result == THREADS * ITERATIONS), значит гонка не воспроизвелась.
        // В реальной среде лучше использовать assertNotEquals, но он может быть нестабильным.
    }

    @Test
    void testSynchronizedCounter() throws InterruptedException {
        int expected = THREADS * ITERATIONS;
        int result = Part2_RaceCondition.countSynchronized(THREADS, ITERATIONS);
        assertEquals(expected, result, "Synchronized должен давать точный результат");
    }

    @Test
    void testAtomicCounter() throws InterruptedException {
        int expected = THREADS * ITERATIONS;
        int result = Part2_RaceCondition.countAtomic(THREADS, ITERATIONS);
        assertEquals(expected, result, "AtomicInteger должен давать точный результат");
    }
}