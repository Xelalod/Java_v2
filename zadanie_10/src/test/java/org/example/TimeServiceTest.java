package org.example;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.Period;
import static org.junit.jupiter.api.Assertions.*;

class TimeServiceTest {
    @Test
    void getEndDateShouldAddMonthsToToday() {
        Member m = new Member("Тест", "Gold", 12);
        LocalDate expected = LocalDate.now().plusMonths(12);
        assertEquals(expected, TimeService.getEndDate(m));
    }

    @Test
    void getRemainingPeriodShouldReturnCorrectMonths() {
        Member m = new Member("Тест", "Gold", 3);
        Period period = TimeService.getRemainingPeriod(m);
        assertEquals(3, period.getMonths());
    }
}