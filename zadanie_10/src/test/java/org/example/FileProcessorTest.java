package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class FileProcessorTest {
    @Test
    void loadMembersShouldSkipBrokenLinesAndParseCorrectly(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("test.txt");
        Files.write(file, List.of(
                "1;Alice;Gold;12",
                "broken_line",
                "2;Bob;Silver;6"
        ));

        List<Member> loaded = FileProcessor.loadMembers(file);

        assertEquals(2, loaded.size()); // Битая строка отсеяна
        assertEquals("Alice", loaded.get(0).getName());
        assertEquals("Bob", loaded.get(1).getName());
    }
}