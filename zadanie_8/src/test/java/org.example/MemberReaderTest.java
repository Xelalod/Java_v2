package org.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MemberReaderTest {
    @Test
    void readFromLines_skipsBrokenLines() {
        List<String> lines = List.of(
                "1;Alice;Gold;12",               // (1)
                "broken_line",                   // Битая
                "2;Bob;Silver;6",                // (2)
                "3;Charlie;Gold;not_a_number",   // Битая
                "4;David;Bronze;3"               // (3)
        );

        List<Member> members = MemberReader.readFromLines(lines);

        // Ожидаем 3 валидные строки: Alice, Bob, David
        assertEquals(3, members.size());

        assertEquals("Alice", members.get(0).getName());
        assertEquals("Bob", members.get(1).getName());
        assertEquals("David", members.get(2).getName());
    }

    @Test
    void readFromLines_emptyInput() {
        assertEquals(0, MemberReader.readFromLines(List.of()).size());
    }
}