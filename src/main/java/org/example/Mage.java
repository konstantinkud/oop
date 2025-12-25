package org.example;

public class Mage extends Character implements Attacker {

    public Mage(String name) {
        super(name, 100);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " кастует огненный шар 🔥");
    }

    @Override
    public void sayHello() {
        System.out.println("Я маг. Знание — сила.");
    }
}
