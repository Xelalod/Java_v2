//      Entity / поля	        Фильтр + сортировка	    groupingBy    findBest	         java.time
// Member(name,plan,months)	      months≥6 → name	       plan	     max months	  дата окончания абонемента

package org.example;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Путь к вашему файлу. Убедитесь, что он лежит в корне проекта (или укажите полный путь).
        Path filePath = Path.of("members.txt");

        List<Member> members;
        try {
            members = FileProcessor.loadMembers(filePath);
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return;
        }

        System.out.println("--- 1. Исходный список (прочитан из файла) ---");
        members.forEach(System.out::println);

        // --- 2. Три конвейера Stream ---
        System.out.println("\n--- 2. Конвейеры Stream ---");

        // фильтр + map + sort
        List<String> filteredSortedNames = members.stream()
                .filter(m -> m.getMonths() >= 6)
                .map(Member::getName)
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Фильтр+map+sort (имена с months>=6): " + filteredSortedNames);

        // агрегат (average/sum/count)
        double averageMonths = members.stream()
                .mapToInt(Member::getMonths)
                .average()
                .orElse(0.0);
        long countGold = members.stream()
                .filter(m -> m.getPlan().equals("Gold"))
                .count();
        System.out.println("Агрегат: Среднее кол-во месяцев = " + averageMonths + ", Кол-во Gold = " + countGold);

        // anyMatch / allMatch
        boolean anyPlatinum = members.stream().anyMatch(m -> m.getPlan().equals("Platinum"));
        boolean allValidMonths = members.stream().allMatch(m -> m.getMonths() > 0);
        System.out.println("anyMatch (есть Platinum): " + anyPlatinum + ", allMatch (все months > 0): " + allValidMonths);

        // --- 3. groupingBy по полю варианта (поле plan) ---
        System.out.println("\n--- 3. groupingBy (по полю plan) ---");
        Map<String, List<Member>> groupedByPlan = MemberService.groupByPlan(members);
        groupedByPlan.forEach((plan, list) -> System.out.println(plan + ": " + list.size() + " чел."));

        // --- 4. Optional<Entity> findBest() ---
        System.out.println("\n--- 4. findBest (max months) ---");
        Optional<Member> bestMember = MemberService.findBest(members);

        // 1. Необязательный результат через map
        String reportString = bestMember
                .map(m -> "Лучший участник: " + m.getName() + ", критерий (месяцев): " + m.getMonths())
                .orElse("Нет данных");
        System.out.println("Отчет (Optional.map + orElse): " + reportString);

        // 2. Обязательный результат через orElseThrow
        try {
            Member requiredMember = bestMember.orElseThrow(
                    () -> new NoSuchElementException("Нет данных для выбора лучшего объекта")
            );
            System.out.println("Объект получен (orElseThrow): " + requiredMember);
            if (reportString.contains(requiredMember.getName())) {
                System.out.println("Проверка пройдена: строка и объект соответствуют друг другу.");
            }
        } catch (NoSuchElementException e) {
            System.out.println("Поймано исключение: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        // Проверка на пустом списке
        System.out.println("\n--- 4.1 Проверка на пустом списке ---");
        List<Member> emptyList = Collections.emptyList();
        Optional<Member> emptyBest = MemberService.findBest(emptyList);
        try {
            emptyBest.orElseThrow(() -> new NoSuchElementException("Нет данных для выбора лучшего объекта"));
        } catch (NoSuchElementException e) {
            System.out.println("Пустой список: Поймано ожидаемое исключение -> " + e.getMessage());
        }

        // --- 5. Задача на java.time ---
        System.out.println("\n--- 5. java.time (дата окончания абонемента) ---");
        LocalDate today = LocalDate.now();
        // Возьмем, например, второго участника для примера
        Member sampleMember = members.get(1);
        LocalDate endDate = today.plusMonths(sampleMember.getMonths());
        Period period = Period.between(today, endDate);
        System.out.println("Участник: " + sampleMember.getName() + " (план: " + sampleMember.getMonths() + " мес.)");
        System.out.println("Дата окончания: " + endDate + " (через " + period.getMonths() + " мес. и " + period.getDays() + " дн.)");
    }
}