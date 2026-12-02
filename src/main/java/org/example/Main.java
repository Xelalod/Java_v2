package org.example;

public class Main {
     /** сервисный метод, принимающий Calculation. */
    public static double calculateSum(Character[] characters, Calculation calc) {
        double sum = 0;
        for (Character c : characters) {
            sum += calc.calculate(c);
        }
        return sum;
    }
    /**  печати отфильтрованных данных. */
    public static void printFiltered(Character[] characters, Selection selection) {
        for (Character c : characters) {
            if (selection.test(c)) {
                System.out.println("Подходит: " + c.getName()
                        + " (Power: " + c.power() + ")");
            }
        }
    }

    public static void main(String[] args) {

        Character[] party = {
                new Warrior("Артас", 10),
                new Mage("Джайна", 8),
                new Healer("Андуин", 12)
        };

        // --- Пункт 2: Calculation через анонимный класс ---
        Calculation anonCalc = new Calculation() {
            @Override
            public double calculate(Character character) {
                return character.power();
            }
        };

        // --- Пункт 2: Calculation через лямбду ---
        Calculation lambdaCalc = character -> character.power();

        double sumAnon = calculateSum(party, anonCalc);
        double sumLambda = calculateSum(party, lambdaCalc);

        System.out.println("Сумма (анонимный класс): " + sumAnon);
        System.out.println("Сумма (лямбда): " + sumLambda);
        System.out.println("Суммы совпадают: " + (sumAnon == sumLambda));
        System.out.println();

        // --- Пункт 3: Selection с захватом effectively final переменной ---
        final double thresholdLow = 15.0;
        final double thresholdHigh = 25.0;

        Selection lowSelection = c -> c.power() > thresholdLow;
        Selection highSelection = c -> c.power() > thresholdHigh;

        System.out.println("--- Отбор с порогом > " + thresholdLow + " ---");
        printFiltered(party, lowSelection);

        System.out.println("--- Отбор с порогом > " + thresholdHigh + " ---");
        printFiltered(party, highSelection);
        System.out.println();

        // --- Пункт 4: ссылка на метод + Runnable ---
        CharacterService service = new CharacterService(party);
        Runnable report = service::printReport;

        System.out.println("--- Запуск отчёта через Runnable ---");
        report.run();

        // Демонстрация default-метода интерфейса Fightable (пункт 5)
        System.out.println();
        System.out.println("--- Боевой клич ---");
        for (Character c : party) {
            if (c instanceof Fightable f) {
                f.battleCry();
            }
        }
    }
}