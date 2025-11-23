package Animals;

public class Dog extends Mammal implements AnimalBehavior {
    private String breed;
    
    public Dog() {
        this.breed = "Mixed";
    }
    
    public Dog(String name, int age, double weight, String furColor, String breed) {
        super(name, age, weight, furColor);
        this.breed = breed;
    }
    
    public Dog(String name, String breed) {
        super(name, "Unknown Color");
        this.breed = breed;
    }


    public void guardHouse() {
        System.out.println(getName() + " is guarding the house.");
    }

    @Override
    public void eat() {
        System.out.println("Dog eats meat.");
    }

    @Override
    public void getVoice() {
        System.out.println("Dog barks");
    }
    @Override
    public void sleep() {
        System.out.println("Dog sleeps");
    }

    @Override
    public void move() {
        System.out.println("Dog runs.");
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public String toString() {
        return super.toString() + ", Breed: " + breed;
    }
}
