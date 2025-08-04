package ra.entity;

public class Cat extends Pet {

    public Cat() {
        super();
    }

    public Cat(String petId, String name, int age) {
        super(petId, name, age);
    }

    @Override
    public void speak() {
        System.out.println("Meo meo");
    }
}
