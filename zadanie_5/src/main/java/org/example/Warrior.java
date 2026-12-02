package org.example;

/** Формула воина: сила + бонус за агрессию. */
public class Warrior extends Character implements Fightable {

    public Warrior(String name, double basePower) {
        super(name, basePower);
    }

    @Override
    public double power() {
        return getBasePower() * 1.5;
    }

    @Override
    public void fight() {
        System.out.println(getName() + " наносит удар мечом!");
    }
}