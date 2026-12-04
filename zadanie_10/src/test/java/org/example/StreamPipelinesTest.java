package org.example;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class StreamPipelinesTest {
    private final List<Member> members = Arrays.asList(
            new Member("Иван", "Gold", 12),
            new Member("Анна", "Silver", 6),
            new Member("Сергей", "Gold", 24),
            new Member("Дмитрий", "Platinum", 3)
    );

    @Test
    void getFilteredSortedNamesShouldReturnFilteredAndSorted() {
        List<String> result = StreamPipelines.getFilteredSortedNames(members);
        assertEquals(Arrays.asList("Анна", "Иван", "Сергей"), result);
    }

    @Test
    void getAverageMonthsShouldReturnCorrectAverage() {
        // (12+6+24+3)/4 = 11.25
        assertEquals(11.25, StreamPipelines.getAverageMonths(members), 0.001);
    }

    @Test
    void countGoldShouldReturnCount() {
        assertEquals(2, StreamPipelines.countGold(members));
    }

    @Test
    void hasPlatinumShouldReturnTrue() {
        assertTrue(StreamPipelines.hasPlatinum(members));
    }

    @Test
    void allMonthsPositiveShouldReturnTrue() {
        assertTrue(StreamPipelines.allMonthsPositive(members));
    }
}