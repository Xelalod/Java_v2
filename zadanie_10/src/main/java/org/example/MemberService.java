package org.example;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class MemberService {

    public static Optional<Member> findBest(List<Member> list) {
        if (list == null || list.isEmpty()) {
            return Optional.empty();
        }
        return list.stream()
                .max(Comparator.comparingInt(Member::getMonths));
    }

    public static Map<String, List<Member>> groupByPlan(List<Member> list) {
        return list.stream()
                .collect(Collectors.groupingBy(Member::getPlan));
    }
}