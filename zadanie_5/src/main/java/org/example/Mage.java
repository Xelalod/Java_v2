package org.example;

/** Формула мага: сила + бонус за интеллект. */
public class Mage extends Character implements Fightable {

    public Mage(String name, double basePower) {
        super(name, basePower);
    }

    @Override
    public double power() {
        return getBasePower() * 2.0;
    }

    @Override
    public void fight() {
        System.out.println(getName() + " кастует огненный шар!");
    }
}