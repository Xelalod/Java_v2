package org.example;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<Member> members = MemberReader.read("members.txt");
        System.out.println("Прочитано: " + members.size() + "\n");

        Map<String, List<Member>> grouped = CollectionUtils.groupByPlan(members);
        System.out.println("--- Группы по плану ---");
        grouped.forEach((plan, list) -> System.out.println(plan + ": " + list.size()));

        Set<String> names = CollectionUtils.uniqueNames(members);
        System.out.println("\nСписок=" + members.size() + ", уникальных имён=" + names.size());

        Comparator<Member> byMonthsDesc = Comparator.comparingInt(Member::getMonths).reversed();
        System.out.println("\n--- Топ-3 ---");
        CollectionUtils.top3ByMonthsDesc(members, byMonthsDesc).forEach(System.out::println);

        Predicate<Member> longTerm = m -> m.getMonths() > 10;
        List<Member> filtered = CollectionUtils.filter(members, longTerm);

        Function<Member, String> report = m ->
                "ID=" + m.getId() + ", name=" + m.getName() + ", months=" + m.getMonths();
        Consumer<String> printer = System.out::println;

        System.out.println("\n--- Отчет по отобранным (> 10) ---");
        filtered.forEach(m -> printer.accept(report.apply(m)));

        Calculation<Member> extractor = m -> m.getMonths();
        System.out.println("\nСумма месяцев (все): " + CollectionUtils.sum(members, extractor));
        System.out.println("Сумма месяцев (filtered): " + CollectionUtils.sum(filtered, extractor));
        System.out.println("Сумма месяцев (пустой): " + CollectionUtils.sum(List.<Member>of(), extractor));
    }
}