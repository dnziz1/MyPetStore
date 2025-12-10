public class Dog extends Pet{
    private String color;
    private final String breed;

    public Dog(String name, int age, String color, String breed) {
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

    @Override
    public void makeSound() {
        super.makeSound();
        IO.println("and also goes Woof");
    }
}
