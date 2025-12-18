package com.interfaces;

public interface IAnimalActions {
    void sleep();
    default void makeSound() {
        IO.println("Humph!");
    }

    static void identify() {
        IO.println("I identify as an animal.");
    }

    static void printAnimal(Dog dog) {
        IO.println("Name is " + dog.getName());
    }
}
