package ra.entity;

public class Dog extends Pet {

    public Dog() {
        super();
    }

    public Dog(String petId, String name, int age) {
        super(petId, name, age);
    }

    @Override
    public void speak() {
        System.out.println("Gâu gâu");
    }
}
