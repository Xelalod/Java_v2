package org.example;

public interface Fightable {

    void fight();

    /** default-метод в одном из интерфейсов (пункт 5 задания). */
    default void battleCry() {
        System.out.println("За честь и славу!");
    }
}