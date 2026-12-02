package org.example;

import java.util.Collection;

public class AutoServiceUtils {

    // Wildcard по правилу PECS:
    // <? super T> - Consumer (мы записываем в очередь)
    // <? extends T> - Producer (мы читаем из коллекции)
    public static <T> void loadCars(AutoServiceQueue<? super T> destinationQueue, Collection<? extends T> source) {
        for (T item : source) {
            destinationQueue.enqueue(item);
        }
    }
}