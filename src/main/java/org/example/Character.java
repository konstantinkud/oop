package org.example;


//Инкапсуляция — поле private защищает объект от неконтролируемых изменений
//Наследование — другие классы будут extends Character
public abstract class Character {

    private String name;
    private int health;

    public Character(String name, int health) {
        this.name = name;
        this.health = health;
    }

    public void takeDamage(int damage) {
        health -= damage;
        System.out.println(name + " получил урон: " + damage);
    }

    public int getHealth() {
        return health;
    }

    public String getName() {
        return name;
    }

    public abstract void sayHello();
}
