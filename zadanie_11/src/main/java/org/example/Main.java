package org.example;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("=== Часть 1: Потоки и join ===");
            Part1_Threads.run();

            System.out.println("=== Часть 2: Гонка и её устранение ===");
            Part2_RaceCondition.run();

            System.out.println("=== Часть 3: ExecutorService и Future ===");
            Part3_ExecutorService.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}