public class Cat extends Pet implements IFeedable{
    private String color;
    private final String breed;

    public Cat(String name, int age, String color, String breed) {
        super(name, "Dog", age);
        this.color = color;
        this.breed = breed;
    }



    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getBreed() {
        return breed;
    }


    public void makeSound() {
        IO.println("Meow");
    }

    public void eat() {
        IO.println("Sloppy eating.");
    }

    @Override
    void doSomething() {

    }
}

