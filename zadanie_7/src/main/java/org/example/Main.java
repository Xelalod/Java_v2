package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println(" Тест Автосервиса со строками ");
        AutoServiceQueue<String> stringQueue = new AutoServiceQueue<>();
        stringQueue.enqueue("Lada");
        stringQueue.enqueue("Toyota");
        stringQueue.enqueue("Lada");

        System.out.println("До удаления: " + stringQueue.size());
        stringQueue.removeAllOccurrences("Lada");
        System.out.println("После удаления Lada: " + stringQueue.size());
        System.out.println("Первая машина: " + stringQueue.dequeue());

        System.out.println("\n Тест Автосервиса с числами ");
        AutoServiceQueue<Integer> intQueue = new AutoServiceQueue<>();
        intQueue.enqueue(10);
        intQueue.enqueue(20);
        intQueue.enqueue(10);

        System.out.println("До удаления: " + intQueue.size());
        intQueue.removeAllOccurrences(10);
        System.out.println("После удаления: " + intQueue.size());

        System.out.println("\n Тест Wildcard (PECS) ");
        AutoServiceQueue<Number> numberQueue = new AutoServiceQueue<>();
        List<Integer> numbers = List.of(1, 2, 3);
        AutoServiceUtils.loadCars(numberQueue, numbers);
        System.out.println("Загружено через Wildcard: " + numberQueue.size());

        System.out.println("\n Тест Pair ");
        Pair<String, Integer> pair = Pair.of("Toyota", 2020);
        System.out.println(pair);
    }
}