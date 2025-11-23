package Animals;

public class Pigeon extends Bird implements AnimalBehavior{
    private String species;

    public Pigeon() {
        super();
        this.species = "Rock Dove";
    }

    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    public Pigeon(String name, String species) {
        super(name, "Grey");
        this.species = species;
    }

    public void deliverMessage() {
        System.out.println(getName() + " is flying home.");
    }

    @Override
    public void eat() {
        System.out.println("Pigeon is eating breadcrumbs in the park.");
    }

    @Override
    public void getVoice() {
        System.out.println("Pigeon coos and chirps.");
    }
    @Override
    public void sleep() {
        System.out.println("Pigeon sleeps.");
    }

    @Override
    public void move() {
        System.out.println("Pigeon flies.");
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    @Override
    public String toString() {
        return super.toString() + ", Species: " + species;
    }
}
