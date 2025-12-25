package org.example;

public class Main {

    public static void main(String[] args) {

        // Mage и Warrior наследуют класс Character и все его методы (Наследование)
        // Интерфейс Attacker говорит что объект должен атаковать, но каждый объект атакует по-разному (Полиморфизм)
        // В классе Character name, health приватные, чтобы их нельзя было изменить и доступ только через геттеры (Инкапсуляция)
        // Абстрактный класс Character описывает общего персонажа и его поведение, не привязываясь к конкретной реализации (Абстракция)

        Attacker warrior = new Warrior("Артур");
        Attacker mage = new Mage("Мерлин");

        warrior.attack();
        mage.attack();

        System.out.println();

        Character[] characters = {
                new Warrior("Леонид"),
                new Mage("Гендальф")
        };

        for (Character c : characters) {
            c.sayHello();
            c.takeDamage(20);
            System.out.println("Здоровье: " + c.getHealth());
            System.out.println();
        }
    }
}
