package org.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculationTest {
    private final Calculation<Member> months = m -> m.getMonths();

    @Test
    void sum_normalCase() {
        List<Member> list = List.of(
                new Member(1, "A", "Gold", 10),
                new Member(2, "B", "Silver", 20)
        );
        assertEquals(30.0, CollectionUtils.sum(list, months), 1e-9);
    }

    @Test
    void sum_emptyListReturnsZero() {
        assertEquals(0.0, CollectionUtils.sum(List.<Member>of(), months), 1e-9);
    }
}