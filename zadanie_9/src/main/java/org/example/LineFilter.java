package org.example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class LineFilter {

    /**
     * Читает src, оставляет строки, содержащие filterRule, и записывает в dst.
     * Возвращает количество оставленных строк.
     */
    public static int filter(Path src, Path dst, String filterRule) throws IOException {
        List<String> lines = Files.readAllLines(src, StandardCharsets.UTF_8);

        List<String> filtered = lines.stream()
                .filter(line -> line.contains(filterRule))
                .collect(Collectors.toList());

        Files.write(dst, filtered, StandardCharsets.UTF_8);
        return filtered.size();
    }
}