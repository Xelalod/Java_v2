package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MemberReader {

    public static List<Member> read(String fileName) {
        List<Member> members = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNumber = 0;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                String[] parts = line.split(";");
                if (parts.length != 4) {
                    System.err.println("Пропущена битая строка " + lineNumber + ": " + line);
                    continue;
                }
                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    String plan = parts[2].trim();
                    int months = Integer.parseInt(parts[3].trim());
                    members.add(new Member(id, name, plan, months));
                } catch (NumberFormatException e) {
                    System.err.println("Ошибка формата числа в строке " + lineNumber + ": " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
        }
        return members;
    }

    // Обновленный метод для тестов
    public static List<Member> readFromLines(List<String> lines) {
        List<Member> members = new ArrayList<>();
        int lineNumber = 0;
        for (String line : lines) {
            lineNumber++;
            String[] parts = line.split(";");
            if (parts.length != 4) {
                System.err.println("Пропущена битая строка " + lineNumber + ": " + line);
                continue;
            }
            try {
                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                String plan = parts[2].trim();
                int months = Integer.parseInt(parts[3].trim());
                members.add(new Member(id, name, plan, months));
            } catch (NumberFormatException e) {
                System.err.println("Ошибка формата числа в строке " + lineNumber + ": " + line);
            }
        }
        return members;
    }
}