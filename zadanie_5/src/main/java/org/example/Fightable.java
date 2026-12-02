package org.example;

public interface Fightable {

    void fight();

    default void battleCry() {
        System.out.println("За честь и славу!");
    }
}