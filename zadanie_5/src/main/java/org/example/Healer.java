package org.example;

/** Формула лекаря: сила + бонус за поддержку. */
public class Healer extends Character implements Healable {

    public Healer(String name, double basePower) {
        super(name, basePower);
    }

    @Override
    public double power() {
        return getBasePower() * 1.2;
    }

    @Override
    public void heal() {
        System.out.println(getName() + " восстанавливает здоровье союзника!");
    }
}