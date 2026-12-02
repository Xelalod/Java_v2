package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class FileProcessor {

    // Метод читает файл и возвращает готовый список участников
    public static List<Member> loadMembers(Path filePath) throws IOException {
        try (var lines = Files.lines(filePath)) {
            return lines
                    // Разделяем строку по точке с запятой (лимит -1 нужен, чтобы пустые строки не ломали парсинг)
                    .map(line -> line.split(";", -1))
                    // Фильтруем: строка должна содержать ровно 4 элемента (id, name, plan, months)
                    .filter(arr -> arr.length == 4)
                    // Преобразуем в объект Member, пропуская id
                    .map(arr -> new Member(arr[1], arr[2], Integer.parseInt(arr[3])))
                    .collect(Collectors.toList());
        }
    }
}