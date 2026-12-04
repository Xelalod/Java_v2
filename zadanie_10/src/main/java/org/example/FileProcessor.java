package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class FileProcessor {
    public static List<Member> loadMembers(Path filePath) throws IOException {
        try (var lines = Files.lines(filePath)) {
            return lines
                    .map(line -> line.split(";", -1))
                    .filter(arr -> arr.length == 4)
                    .map(arr -> new Member(arr[1], arr[2], Integer.parseInt(arr[3])))
                    .collect(Collectors.toList());
        }
    }
}