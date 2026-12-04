package org.example;

import java.util.List;
import java.util.stream.Collectors;

public class StreamPipelines {

    // фильтр + map + sort
    public static List<String> getFilteredSortedNames(List<Member> members) {
        return members.stream()
                .filter(m -> m.getMonths() >= 6)
                .map(Member::getName)
                .sorted()
                .collect(Collectors.toList());
    }

    // агрегат average
    public static double getAverageMonths(List<Member> members) {
        return members.stream()
                .mapToInt(Member::getMonths)
                .average()
                .orElse(0.0);
    }

    // агрегат count
    public static long countGold(List<Member> members) {
        return members.stream()
                .filter(m -> m.getPlan().equals("Gold"))
                .count();
    }

    // anyMatch
    public static boolean hasPlatinum(List<Member> members) {
        return members.stream().anyMatch(m -> m.getPlan().equals("Platinum"));
    }

    // allMatch
    public static boolean allMonthsPositive(List<Member> members) {
        return members.stream().allMatch(m -> m.getMonths() > 0);
    }
}
