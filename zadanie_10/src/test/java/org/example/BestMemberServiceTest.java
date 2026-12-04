package org.example;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class BestMemberServiceTest {
    private final List<Member> members = Arrays.asList(
            new Member("Иван", "Gold", 12),
            new Member("Сергей", "Gold", 24)
    );

    @Test
    void findBestShouldReturnMaxMonthsMember() {
        Optional<Member> best = BestMemberService.findBest(members);
        assertTrue(best.isPresent());
        assertEquals("Сергей", best.get().getName());
    }

    @Test
    void findBestShouldReturnEmptyForEmptyList() {
        assertTrue(BestMemberService.findBest(Collections.emptyList()).isEmpty());
    }

    @Test
    void getReportShouldReturnStringWithBest() {
        Optional<Member> best = BestMemberService.findBest(members);
        String report = BestMemberService.getReport(best);
        assertTrue(report.contains("Сергей"));
        assertTrue(report.contains("24"));
    }

    @Test
    void getReportShouldReturnNoDataForEmpty() {
        assertEquals("Нет данных", BestMemberService.getReport(Optional.empty()));
    }

    @Test
    void getRequiredShouldThrowExceptionIfEmpty() {
        assertThrows(NoSuchElementException.class,
                () -> BestMemberService.getRequired(Optional.empty()));
    }

    @Test
    void getRequiredShouldReturnMemberIfPresent() {
        Optional<Member> best = BestMemberService.findBest(members);
        assertEquals("Сергей", BestMemberService.getRequired(best).getName());
    }
}