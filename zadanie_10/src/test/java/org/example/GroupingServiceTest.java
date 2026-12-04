package org.example;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class GroupingServiceTest {
    @Test
    void groupByPlanShouldGroupCorrectly() {
        List<Member> members = Arrays.asList(
                new Member("Иван", "Gold", 12),
                new Member("Анна", "Silver", 6),
                new Member("Сергей", "Gold", 24)
        );
        Map<String, List<Member>> grouped = GroupingService.groupByPlan(members);

        assertEquals(2, grouped.size());
        assertEquals(2, grouped.get("Gold").size());
        assertEquals(1, grouped.get("Silver").size());
    }
}