package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

public class CollectionUtils {

    public static Map<String, List<Member>> groupByPlan(List<Member> members) {
        Map<String, List<Member>> grouped = new HashMap<>();
        for (Member m : members) {
            grouped.computeIfAbsent(m.getPlan(), k -> new ArrayList<>()).add(m);
        }
        return grouped;
    }

    public static Set<String> uniqueNames(List<Member> members) {
        Set<String> names = new HashSet<>();
        for (Member m : members) {
            names.add(m.getName());
        }
        return names;
    }

    public static List<Member> top3ByMonthsDesc(List<Member> members, Comparator<Member> comparator) {
        List<Member> sorted = new ArrayList<>(members);
        sorted.sort(comparator);
        return sorted.subList(0, Math.min(3, sorted.size()));
    }

    public static <T> double sum(List<T> values, Calculation<T> calculation) {
        double total = 0;
        for (T value : values) {
            total += calculation.calculate(value);
        }
        return total;
    }

    public static List<Member> filter(List<Member> members, Predicate<Member> predicate) {
        List<Member> result = new ArrayList<>();
        for (Member m : members) {
            if (predicate.test(m)) {
                result.add(m);
            }
        }
        return result;
    }
}