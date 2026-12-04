package org.example;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Part1_ThreadsTest {

    @Test
    void testGenerateLines() {
        // 2 потока по 3 строки = 6 строк
        List<String> lines = Part1_Threads.generateLines(2, 3, "taxi");

        assertEquals(6, lines.size(), "Должно быть сгенерировано 6 строк");

        // Проверяем формат (тема#idПотока#номерСтроки)
        assertTrue(lines.contains("taxi#0#0"));
        assertTrue(lines.contains("taxi#1#2"));
    }
}