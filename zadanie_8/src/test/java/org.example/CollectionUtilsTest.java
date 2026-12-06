package org.example;

import org.junit.jupiter.api.Test;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class CollectionUtilsTest {
    private List<Member> sample() {
        return List.of(
                new Member(1, "Alice", "Gold", 12),
                new Member(2, "Bob", "Silver", 6),
                new Member(3, "Charlie", "Gold", 24),
                new Member(4, "David", "Bronze", 3),
                new Member(5, "Eve", "Silver", 12),
                new Member(6, "Frank", "Gold", 36)
        );
    }

    @Test
    void groupByPlan_groupsCorrectly() {
        Map<String, List<Member>> grouped = CollectionUtils.groupByPlan(sample());
        assertEquals(3, grouped.size());
        assertEquals(3, grouped.get("Gold").size());
        assertEquals(2, grouped.get("Silver").size());
    }

    @Test
    void uniqueNames_detectsDuplicates() {
        List<Member> list = List.of(
                new Member(1, "Alice", "Gold", 1),
                new Member(2, "Alice", "Silver", 2)
        );
        Set<String> names = CollectionUtils.uniqueNames(list);
        assertEquals(1, names.size());
    }

    @Test
    void top3ByMonthsDesc_returnsTopThree() {
        Comparator<Member> byMonthsDesc = Comparator.comparingInt(Member::getMonths).reversed();
        List<Member> top3 = CollectionUtils.top3ByMonthsDesc(sample(), byMonthsDesc);
        assertEquals(3, top3.size());
        assertEquals("Frank", top3.get(0).getName()); // 36
        assertEquals("Charlie", top3.get(1).getName()); // 24
    }

    @Test
    void filter_emptyResult() {
        List<Member> filtered = CollectionUtils.filter(sample(), m -> m.getMonths() > 1000);
        assertTrue(filtered.isEmpty());
    }
}