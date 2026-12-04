package org.example;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        Path filePath = Path.of("members.txt");
        List<Member> members;

        try {
            members = FileProcessor.loadMembers(filePath);
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return;
        }

        System.out.println("--- Конвейеры ---");
        System.out.println("Имена (months>=6): " + StreamPipelines.getFilteredSortedNames(members));
        System.out.println("Среднее месяцев: " + StreamPipelines.getAverageMonths(members));
        System.out.println("Кол-во Gold: " + StreamPipelines.countGold(members));
        System.out.println("Есть Platinum: " + StreamPipelines.hasPlatinum(members));
        System.out.println("Все месяцы > 0: " + StreamPipelines.allMonthsPositive(members));

        System.out.println("\n--- Группировка ---");
        Map<String, List<Member>> grouped = GroupingService.groupByPlan(members);
        grouped.forEach((plan, list) -> System.out.println(plan + ": " + list.size()));

        System.out.println("\n--- Optional ---");
        Optional<Member> best = BestMemberService.findBest(members);
        System.out.println("Отчет (map+orElse): " + BestMemberService.getReport(best));

        try {
            Member required = BestMemberService.getRequired(best);
            System.out.println("Объект (orElseThrow): " + required);
        } catch (Exception e) {
            System.out.println("Исключение: " + e.getMessage());
        }

        System.out.println("\n--- java.time ---");
        if (!members.isEmpty()) {
            Member sample = members.get(0);
            System.out.println("Участник: " + sample.getName());
            System.out.println("Дата окончания: " + TimeService.getEndDate(sample));
            System.out.println("Осталось: " + TimeService.getRemainingPeriod(sample));
        }
    }
}