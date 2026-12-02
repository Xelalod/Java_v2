package org.example;

/**
 * Абстрактный базовый класс с общим состоянием и абстрактным методом расчёта power().
 */
public abstract class Character {

    private final String name;
    private final double basePower;

    public Character(String name, double basePower) {
        this.name = name;
        this.basePower = basePower;
    }

    public String getName() {
        return name;
    }

    protected double getBasePower() {
        return basePower;
    }

    /** Абстрактный метод расчёта — каждый наследник реализует свою формулу. */
    public abstract double power();
}