package org.example;

public class Warrior extends Character implements Attacker {

    public Warrior(String name) {
        super(name, 150);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " бьет мечом ⚔️");
    }

    @Override
    public void sayHello() {
        System.out.println("Я воин. За честь!");
    }
}
