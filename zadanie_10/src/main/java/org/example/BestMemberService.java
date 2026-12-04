package org.example;

import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

public class BestMemberService {

    // Возвращает Optional (пустой, если списка нет или он пуст)
    public static Optional<Member> findBest(List<Member> members) {
        if (members == null || members.isEmpty()) {
            return Optional.empty();
        }
        return members.stream()
                .max(Comparator.comparingInt(Member::getMonths));
    }

    // Необязательный результат через map + orElse
    public static String getReport(Optional<Member> best) {
        return best
                .map(m -> "Лучший: " + m.getName() + " (" + m.getMonths() + " мес.)")
                .orElse("Нет данных");
    }

    // Обязательный результат через orElseThrow
    public static Member getRequired(Optional<Member> best) {
        return best.orElseThrow(
                () -> new NoSuchElementException("Нет данных для выбора лучшего объекта")
        );
    }
}