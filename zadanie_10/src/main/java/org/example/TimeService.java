package org.example;

import java.time.LocalDate;
import java.time.Period;

public class TimeService {

    public static LocalDate getEndDate(Member member) {
        return LocalDate.now().plusMonths(member.getMonths());
    }

    public static Period getRemainingPeriod(Member member) {
        LocalDate today = LocalDate.now();
        LocalDate end = getEndDate(member);
        return Period.between(today, end);
    }
}