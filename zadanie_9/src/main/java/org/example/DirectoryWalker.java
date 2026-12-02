package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DirectoryWalker {

    public static List<String> findFilesByExtension(Path dir, String extension) throws IOException {
        try (Stream<Path> paths = Files.list(dir)) {
            return paths
                    .filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(extension))
                    .map(path -> path.getFileName().toString())
                    .collect(Collectors.toList());
        }
    }
}