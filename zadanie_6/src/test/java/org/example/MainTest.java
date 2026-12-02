package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // 1. Нормальный случай: расчет стоимости поездки (теперь возвращает int)
    @Test
    void testCalculateCost_Success() throws InvalidDistanceException {
        Trip trip = new Trip(10.5, 2.0);
        // 10.5 * 2.0 = 21.0 -> приводится к int -> 21
        assertEquals(21, trip.calculateCost(), "Стоимость должна быть 21");
    }

    // 2. Нормальный случай: расчет стоимости с дробными числами
    @Test
    void testCalculateCost_FractionalSuccess() throws InvalidDistanceException {
        Trip trip = new Trip(3.5, 1.5);
        // 3.5 * 1.5 = 5.25 -> (int) отбрасывает дробную часть -> 5
        assertEquals(5, trip.calculateCost(), "3.5 * 1.5 должно быть 5");
    }

    // 3. Ошибочный случай: отрицательная дистанция (нарушение инварианта)
    @Test
    void testTripConstructor_NegativeDistance_ThrowsException() {
        assertThrows(InvalidDistanceException.class, () -> {
            new Trip(-5.0, 2.0);
        }, "Должно выбрасываться InvalidDistanceException при отрицательной дистанции");
    }

    // 4. Граничный случай: нулевая дистанция (нарушение инварианта)
    @Test
    void testTripConstructor_ZeroDistance_ThrowsException() {
        assertThrows(InvalidDistanceException.class, () -> {
            new Trip(0.0, 2.0);
        }, "Должно выбрасываться InvalidDistanceException при дистанции равной 0");
    }

    // 5. Нормальный случай: успешный парсинг числа
    @Test
    void testParseDouble_Success() {
        assertEquals(15.75, Main.parseDouble("15.75"), 1e-9);
        assertEquals(100.0, Main.parseDouble("100"), 1e-9);
    }

    // 6. Ошибочный случай: неверный формат числа
    @Test
    void testParseDouble_InvalidFormat_ThrowsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.parseDouble("abc");
        }, "Должно выбрасываться IllegalArgumentException при неверном формате");

        // Проверяем, что внутри лежит правильная причина (NumberFormatException)
        assertInstanceOf(NumberFormatException.class, exception.getCause(), "Причина должна быть NumberFormatException");
    }
}