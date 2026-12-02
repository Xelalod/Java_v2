package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private final ByteArrayOutputStream out = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(out));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void calculateSum_shouldReturnCorrectSum() {
        Character[] party = {
                new Warrior("Артас", 10),   // 10 * 1.5 = 15
                new Mage("Джайна", 8),      // 8  * 2.0 = 16
                new Healer("Андуин", 12)    // 12 * 1.2 = 14.4
        };

        double result = Main.calculateSum(party, Character::power);

        assertEquals(45.4, result, 1e-9);
    }

    @Test
    void calculateSum_shouldBeZeroForEmptyArray() {
        double result = Main.calculateSum(new Character[]{}, Character::power);
        assertEquals(0.0, result, 1e-9);
    }

    @Test
    void calculateSum_anonymousAndLambdaShouldMatch() {
        Character[] party = {
                new Warrior("Артас", 10),
                new Mage("Джайна", 8)
        };

        Calculation anon = new Calculation() {
            @Override
            public double calculate(Character character) {
                return character.power();
            }
        };
        Calculation lambda = c -> c.power();

        assertEquals(
                Main.calculateSum(party, anon),
                Main.calculateSum(party, lambda),
                1e-9
        );
    }

    @Test
    void printFiltered_shouldPrintOnlyMatching() {
        Character[] party = {
                new Warrior("Артас", 10),   // 15
                new Mage("Джайна", 8),      // 16
                new Healer("Андуин", 12)    // 14.4
        };

        Main.printFiltered(party, c -> c.power() > 15);

        String output = out.toString();
        assertTrue(output.contains("Джайна"));
        assertFalse(output.contains("Артас"));
        assertFalse(output.contains("Андуин"));
    }

    @Test
    void printFiltered_shouldPrintNothingWhenNoMatches() {
        Character[] party = { new Warrior("Артас", 1) };

        Main.printFiltered(party, c -> c.power() > 1000);

        assertTrue(out.toString().trim().isEmpty());
    }

    @Test
    void printFiltered_shouldPrintAllWhenAlwaysTrue() {
        Character[] party = {
                new Warrior("Артас", 10),
                new Mage("Джайна", 8),
                new Healer("Андуин", 12)
        };

        Main.printFiltered(party, c -> true);

        String output = out.toString();
        assertTrue(output.contains("Артас"));
        assertTrue(output.contains("Джайна"));
        assertTrue(output.contains("Андуин"));
    }

    @Test
    void printReport_shouldPrintAllNames() {
        Character[] party = {
                new Warrior("Артас", 10),
                new Mage("Джайна", 8)
        };
        CharacterService service = new CharacterService(party);

        service.printReport();

        String output = out.toString();
        assertTrue(output.contains("Артас"));
        assertTrue(output.contains("Джайна"));
    }
}