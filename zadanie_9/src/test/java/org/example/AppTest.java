package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    // --- Тесты для FileCopier ---

    @Test
    void copy_shouldCopyFileSuccessfully(@TempDir Path tempDir) throws IOException {
        Path src = tempDir.resolve("source.txt");
        Path dst = tempDir.resolve("dest.txt");
        Files.writeString(src, "test data");

        FileCopier.copy(src, dst);

        assertTrue(Files.exists(dst));
        assertEquals("test data", Files.readString(dst));
    }

    @Test
    void copy_shouldThrowException_whenSourceMissing(@TempDir Path tempDir) {
        Path missing = tempDir.resolve("no_such_file.txt");
        Path dst = tempDir.resolve("dest.txt");

        assertThrows(IOException.class, () -> FileCopier.copy(missing, dst));
    }

    // --- Тесты для FileStatistics ---

    @Test
    void analyze_shouldCalculateCorrectStatistics(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("stats.txt");
        // "hello world" (11), "java test" (9), "abc" (3) = 23 символа, 5 слов, 3 строки
        Files.writeString(file, "hello world\njava test\nabc");

        FileStatistics stats = FileStatistics.analyze(file);

        // Используем метод print() с перехватом вывода, так как геттеров нет
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(out));
        stats.print();
        System.setOut(System.out); // Возвращаем обратно (лучше в finally, но для простоты так)

        String output = out.toString();
        assertTrue(output.contains("Строк: 3"));
        assertTrue(output.contains("Слов: 5"));
        assertTrue(output.contains("Символов: 23"));
    }

    // --- Тесты для LineFilter ---

    @Test
    void filter_shouldKeepOnlyMatchingLines(@TempDir Path tempDir) throws IOException {
        Path src = tempDir.resolve("input.txt");
        Path dst = tempDir.resolve("output.txt");
        Files.writeString(src, "item1, stock == 0\nitem2, stock == 5\nitem3, stock == 0");

        int kept = LineFilter.filter(src, dst, "stock == 0");

        assertEquals(2, kept);
        List<String> lines = Files.readAllLines(dst);
        assertEquals(2, lines.size());
        assertTrue(lines.get(0).contains("stock == 0"));
        assertTrue(lines.get(1).contains("stock == 0"));
    }

    @Test
    void filter_shouldReturnZero_whenNoMatches(@TempDir Path tempDir) throws IOException {
        Path src = tempDir.resolve("input.txt");
        Path dst = tempDir.resolve("output.txt");
        Files.writeString(src, "item1, stock == 5\nitem2, stock == 10");

        int kept = LineFilter.filter(src, dst, "stock == 0");

        assertEquals(0, kept);
        assertTrue(Files.readAllLines(dst).isEmpty());
    }

    // --- Тесты для DirectoryWalker ---

    @Test
    void findFilesByExtension_shouldFindOnlyTxtInCurrentDir(@TempDir Path tempDir) throws IOException {
        Files.createFile(tempDir.resolve("file1.txt"));
        Files.createFile(tempDir.resolve("file2.csv"));
        Path subDir = Files.createDirectory(tempDir.resolve("sub"));
        Files.createFile(subDir.resolve("file3.txt")); // не должен попасть

        List<String> found = DirectoryWalker.findFilesByExtension(tempDir, ".txt");

        assertEquals(1, found.size());
        assertTrue(found.contains("file1.txt"));
        assertFalse(found.contains("file3.txt"));
    }

    @Test
    void findFilesByExtension_shouldReturnEmptyList_whenNoMatches(@TempDir Path tempDir) throws IOException {
        Files.createFile(tempDir.resolve("file.md"));

        List<String> found = DirectoryWalker.findFilesByExtension(tempDir, ".txt");

        assertTrue(found.isEmpty());
    }
}