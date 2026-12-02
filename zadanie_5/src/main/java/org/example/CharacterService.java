package org.example;

/** Сервисный класс: работает с массивом Character полиморфно. */
public class CharacterService {

    private final Character[] characters;

    public CharacterService(Character[] characters) {
        this.characters = characters;
    }

    /** Пункт 4 задания: печать отчёта без параметров. */
    public void printReport() {
        System.out.println("=== Отчёт по персонажам ===");
        for (Character c : characters) {
            System.out.println(c.getName() + " — power = " + c.power());
        }
    }

    /** Агрегирует расчёт через переданную реализацию Calculation. */
    public double totalPower(Calculation calc) {
        double sum = 0;
        for (Character c : characters) {
            sum += calc.calculate(c);
        }
        return sum;
    }
}