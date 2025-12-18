import java.util.ArrayList;
import java.util.Scanner;

public class Program {
    static void main() {
 /*       // Procedural
        String name = "Bella";
        String specie = "Dog";
        int age = 3;

        name = "Fred";


        // OOP
        int age = -1;
        Scanner reader = new Scanner(System.in);
        while (age < 0) {
            IO.print("Enter age: ");
            try {
                age = reader.nextInt();
            } catch (Exception e) {
                IO.println("Number not recognised");
                reader.nextLine();
            }
        }

  */
        Pet pet = new Pet("ImaPet", "Not really", 3);

        Dog bella = new Dog("Bella", 3, "brown", "Mongrel");


        IO.println("Name = " + bella.getName());
        IO.println("Specie = " + bella.getSpecie());
        IO.println("Age = " + bella.getAge());

        bella.makeSound();
        bella.celebrateBirthday();

        // Upcasting
        Dog fido = new Dog("Fido", 4, "Black and White", "Border Collie");
        fido.makeSound();
        fido.celebrateBirthday();
        // Downcasting
        // Dog a = new Pet("A", "Dog", 6); Don't do it

        ArrayList<Pet> petList = new ArrayList<>();

        Cat felix = new Cat("Felix", 12, "Black and White", "Moggy");

        petList.add(bella);
        petList.add(fido);
        petList.add(felix);
/*
        for (Pet p : petList) {
            p.makeSound();
        }
 */

        felix.eat();
//        fido.eat() // Fido was created as a Pet and not a Dog object
        IAnimalActions.identify();
        IAnimalActions.printAnimal(fido);
    }
}
