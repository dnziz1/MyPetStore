public abstract class Pet {
    private String name;
    private final String specie;
    int age;

    public Pet(String name, String specie, int age) {
        this.name = name;
        this.specie = specie;
        //this.age = age; // All ages must be positive
        setAge(age);
    }

//    public Pet() {
//        this.name = "No name";
//        this.specie = "Not known";
//        this.age = 0;
//    }
    private void setAge(int age) {
        if (age < 0)
            throw new IllegalArgumentException("Age cannot be negative.");
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecie() {
        return specie;
    }

    public int getAge() {
        return age;
    }

    abstract void doSomething();

/*    public void makeSound() {
        IO.println("Humph!");
    } */

    public void celebrateBirthday() {
        age++;
        IO.println("Happy birthday: Age is now " + age);
    }
}
