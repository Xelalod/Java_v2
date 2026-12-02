package org.example;

// Класс предметной области
public class Trip {
    private double distance;
    private double tariff;

    // Конструктор бросает исключение при нарушении инварианта distance > 0
    public Trip(double distance, double tariff) throws InvalidDistanceException {
        if (distance <= 0) {
            throw new InvalidDistanceException("Нарушение инварианта: distance должно быть > 0. Получено: " + distance);
        }
        this.distance = distance;
        this.tariff = tariff;
    }

    public double getDistance() {
        return distance;
    }

    public double getTariff() {
        return tariff;
    }

    // Метод возвращает целое число
    public int calculateCost() {
        return (int) (distance * tariff);
    }
}