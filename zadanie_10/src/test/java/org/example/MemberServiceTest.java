package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class MemberServiceTest {

    private final List<Member> testMembers = Arrays.asList(
            new Member("Иван", "Gold", 12),
            new Member("Анна", "Silver", 6),
            new Member("Сергей", "Gold", 24),
            new Member("Дмитрий", "Platinum", 3)
    );

    @Test
    void findBestShouldReturnMemberWithMaxMonths() {
        Optional<Member> best = MemberService.findBest(testMembers);
        assertTrue(best.isPresent(), "Результат должен присутствовать");
        assertEquals("Сергей", best.get().getName(), "Лучший участник должен быть Сергей (24 мес.)");
    }

    @Test
    void findBestShouldReturnEmptyForEmptyList() {
        Optional<Member> best = MemberService.findBest(Collections.emptyList());
        assertTrue(best.isEmpty(), "Для пустого списка Optional должен быть пустым");
    }

    @Test
    void findBestShouldReturnEmptyForNull() {
        Optional<Member> best = MemberService.findBest(null);
        assertTrue(best.isEmpty(), "Для null Optional должен быть пустым");
    }

    @Test
    void groupByPlanShouldGroupCorrectly() {
        Map<String, List<Member>> grouped = MemberService.groupByPlan(testMembers);

        assertEquals(3, grouped.size(), "Должно быть 3 уникальных плана");
        assertEquals(2, grouped.get("Gold").size(), "В плане Gold должно быть 2 человека");
        assertEquals(1, grouped.get("Silver").size(), "В плане Silver должен быть 1 человек");
        assertEquals(1, grouped.get("Platinum").size(), "В плане Platinum должен быть 1 человек");
    }

    @Test
    void orElseThrowShouldThrowExceptionWhenBestIsMissing() {
        Optional<Member> emptyBest = MemberService.findBest(Collections.emptyList());

        NoSuchElementException exception = assertThrows(
                NoSuchElementException.class,
                () -> emptyBest.orElseThrow(() -> new NoSuchElementException("Нет данных"))
        );
        assertEquals("Нет данных", exception.getMessage());
    }

    // ТЕСТ ДЛЯ ПАРСЕРА ФАЙЛА
    @Test
    void loadMembersShouldSkipBrokenLinesAndParseCorrectly(@TempDir Path tempDir) throws IOException {
        // Создаем файл, имитирующий ваш members.txt, с битой строкой
        Path testFile = tempDir.resolve("test_members.txt");
        Files.write(testFile, List.of(
                "1;Alice;Gold;12",
                "2;Bob;Silver;6",
                "broken_line_without_semicolons",
                "3;Ivan;Platinum;48"
        ));

        // Вызываем метод
        List<Member> loaded = FileProcessor.loadMembers(testFile);

        // Проверяем, что прочиталось ровно 3 валидные строки (битая отброшена)
        assertEquals(3, loaded.size(), "Должно быть загружено 3 валидных участника");

        // Проверяем корректность парсинга (берем последнего)
        Member last = loaded.get(2);
        assertEquals("Ivan", last.getName());
        assertEquals("Platinum", last.getPlan());
        assertEquals(48, last.getMonths());
    }
}