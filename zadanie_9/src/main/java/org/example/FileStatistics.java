package org.example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileStatistics {

    private final long lines;
    private final long words;
    private final long chars;

    private FileStatistics(long lines, long words, long chars) {
        this.lines = lines;
        this.words = words;
        this.chars = chars;
    }

    public static FileStatistics analyze(Path file) throws IOException {
        List<String> allLines = Files.readAllLines(file, StandardCharsets.UTF_8);

        long lineCount = allLines.size();
        long wordCount = 0;
        long charCount = 0;

        for (String line : allLines) {
            charCount += line.length();
            if (!line.trim().isEmpty()) {
                wordCount += line.trim().split("\\s+").length;
            }
        }

        return new FileStatistics(lineCount, wordCount, charCount);
    }

    public long getLines() {
        return lines;
    }

    public long getWords() {
        return words;
    }

    public long getChars() {
        return chars;
    }

    public void print() {
        System.out.println("Строк: " + lines);
        System.out.println("Слов: " + words);
        System.out.println("Символов: " + chars);
    }
}