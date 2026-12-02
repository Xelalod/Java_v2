package org.example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите путь к папке с данными (например, data/v01): ");
        String folderPathStr = scanner.nextLine().trim();
        Path baseDir = Paths.get(folderPathStr);

        if (!Files.exists(baseDir)) {
            System.out.println("Ошибка: Указанная папка не существует.");
            scanner.close();
            return;
        }

        Path sourceFile = baseDir.resolve("inventory.txt");
        Path outputFile = baseDir.resolve("output.txt");
        Path copyFile = baseDir.resolve("inventory_copy.txt");

        try {
            if (!Files.exists(sourceFile)) {
                Files.writeString(sourceFile,
                        "item1, stock == 0\nitem2, stock == 5\nitem3, stock == 0",
                        StandardCharsets.UTF_8);
                System.out.println("Создан тестовый файл inventory.txt.");
            }

            // 1. Копирование
            System.out.println("\n--- 1. Копирование файла ---");
            FileCopier.copy(sourceFile, copyFile);
            System.out.println("Файл успешно скопирован в: " + copyFile.getFileName());

            // 2. Статистика
            System.out.println("\n--- 2. Статистика входного файла ---");
            FileStatistics stats = FileStatistics.analyze(sourceFile);
            stats.print();

            // 3. Фильтрация
            System.out.println("\n--- 3. Фильтрация строк ---");
            String filterRule = "stock == 0";
            int kept = LineFilter.filter(sourceFile, outputFile, filterRule);
            System.out.println("Найдено и записано строк с условием '" + filterRule + "': " + kept);
            System.out.println("Результат записан в: " + outputFile.getFileName());

            // 4. Обход каталога
            System.out.println("\n--- 4. Обход каталога (файлы .txt) ---");
            List<String> foundFiles = DirectoryWalker.findFilesByExtension(baseDir, ".txt");
            if (foundFiles.isEmpty()) {
                System.out.println("Файлы с расширением .txt не найдены.");
            } else {
                System.out.println("Найденные файлы (.txt):");
                foundFiles.forEach(name -> System.out.println(" - " + name));
            }

        } catch (IOException e) {
            System.err.println("Произошла ошибка ввода-вывода: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}