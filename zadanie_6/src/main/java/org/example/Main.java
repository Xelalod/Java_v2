package org.example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Path LOG_FILE = Paths.get("log.txt");

    // Вынесенный метод для тестирования парсинга
    public static double parseDouble(String input) {
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Неверный формат числа. Введите корректное число.", e);
        }
    }

    public static void main(String[] args) {
        // Режим debug (включается аргументом "debug" при запуске)
        boolean debugMode = args.length > 0 && args[0].equalsIgnoreCase("debug");

        System.out.println("=== Система учета поездок ===");
        System.out.println("Доступные команды: ride, parseTariff, exit");

        boolean running = true;
        while (running) {
            System.out.print("\nВведите команду: ");
            String command = scanner.nextLine().trim();

            try {
                switch (command.toLowerCase()) {
                    case "ride":
                        handleRide();
                        break;
                    case "parsetariff":
                        handleParseTariff();
                        break;
                    case "exit":
                        System.out.println("Выход из программы.");
                        running = false;
                        break;
                    default:
                        System.out.println("Неизвестная команда. Попробуйте снова.");
                }
            } catch (Exception e) {
                // Ошибки не роняют программу
                System.out.println("Ошибка: " + e.getMessage());
                if (debugMode) {
                    e.printStackTrace(); // Печать stack trace в режиме debug
                }
            }
        }
        scanner.close();
    }

    // Обработка команды ride
    private static void handleRide() {
        System.out.print("Введите дистанцию: ");
        String distInput = scanner.nextLine();
        System.out.print("Введите тариф: ");
        String tariffInput = scanner.nextLine();

        // Используем наш метод parseDouble
        double distance = parseDouble(distInput);
        double tariff = parseDouble(tariffInput);

        try {
            Trip trip = new Trip(distance, tariff);

            // Переменная теперь типа int
            int cost = trip.calculateCost();

            // Выводим как целое число (%d)
            System.out.printf("Поездка создана. Стоимость: %d%n", cost);

            logSuccess("ride", "distance=" + distance + ", tariff=" + tariff + ", cost=" + cost);

        } catch (InvalidDistanceException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    private static void handleParseTariff() {
        System.out.print("Введите тариф (число): ");
        String input = scanner.nextLine();

        double tariff = parseDouble(input);
        System.out.println("Тариф успешно распарсен: " + tariff);

        logSuccess("parseTariff", "tariff=" + tariff);
    }

    // Логирование успешных операций в log.txt
    private static void logSuccess(String command, String details) {
        String logEntry = String.format("[%s] Команда: %s | Детали: %s%n",
                java.time.LocalDateTime.now(), command, details);

        try {
            Files.writeString(LOG_FILE, logEntry, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Не удалось записать в лог: " + e.getMessage());
        }
    }
}