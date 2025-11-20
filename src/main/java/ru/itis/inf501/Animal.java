package ru.itis.inf501;

public class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public Animal() {
        this.name = this.getClass().getName();
    }

    public String getName() {
        return this.name;
    }
    public String toString() {
        return "Зверушка" + this.name;
    }
    public void move() {
        System.out.println(name + " moved");
    }
}