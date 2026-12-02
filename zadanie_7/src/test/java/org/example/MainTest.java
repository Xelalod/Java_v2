package org.example;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testQueueDequeueThrowsExceptionWhenEmpty() {
        AutoServiceQueue<String> queue = new AutoServiceQueue<>();
        // Проверка unchecked исключения
        assertThrows(IllegalStateException.class, queue::dequeue);
    }

    @Test
    void testRemoveAllOccurrences_NormalCase() {
        AutoServiceQueue<Integer> queue = new AutoServiceQueue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(1);
        queue.enqueue(3);

        queue.removeAllOccurrences(1);

        assertEquals(2, queue.size());
        assertEquals(2, queue.dequeue());
        assertEquals(3, queue.dequeue());
    }

    @Test
    void testRemoveAllOccurrences_NoMatches() {
        AutoServiceQueue<String> queue = new AutoServiceQueue<>();
        queue.enqueue("A");
        queue.enqueue("B");

        queue.removeAllOccurrences("C");

        assertEquals(2, queue.size());
    }

    @Test
    void testPairFactoryMethod() {
        Pair<String, Integer> pair = Pair.of("Test", 100);

        assertEquals("Test", pair.getFirst());
        assertEquals(100, pair.getSecond());
    }

    @Test
    void testPecsWildcardCopy() {
        AutoServiceQueue<Number> destQueue = new AutoServiceQueue<>();
        List<Integer> sourceList = List.of(10, 20, 30);

        // Проверка работы wildcard <? extends T>
        AutoServiceUtils.loadCars(destQueue, sourceList);

        assertEquals(3, destQueue.size());
        assertEquals(10, destQueue.dequeue());
    }
}