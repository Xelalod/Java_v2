package org.example;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingService {
    public static Map<String, List<Member>> groupByPlan(List<Member> members) {
        return members.stream()
                .collect(Collectors.groupingBy(Member::getPlan));
    }
}