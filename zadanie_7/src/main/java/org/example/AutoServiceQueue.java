package org.example;

import java.util.LinkedList;

public class AutoServiceQueue<T> {
    private final LinkedList<T> elements = new LinkedList<>();

    public void enqueue(T item) {
        elements.addLast(item);
    }

    // Пустая структура -> unchecked-исключение
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Автосервис пуст! Нет машин в очереди.");
        }
        return elements.removeFirst();
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    public int size() {
        return elements.size();
    }

    // Обобщённый алгоритм: удалить все вхождения value
    public void removeAllOccurrences(T value) {
        AutoServiceQueue<T> tempQueue = new AutoServiceQueue<>();
        int originalSize = this.size();

        for (int i = 0; i < originalSize; i++) {
            T current = this.dequeue();
            if (!current.equals(value)) {
                tempQueue.enqueue(current);
            }
        }

        int remainingSize = tempQueue.size();
        for (int i = 0; i < remainingSize; i++) {
            this.enqueue(tempQueue.dequeue());
        }
    }
}