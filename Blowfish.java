package Animals;

public class Blowfish extends Fish implements AnimalBehavior{
    private int diameter;

    public Blowfish() {
        super();
        this.diameter = 10;
    }

    public Blowfish(String name, int age, double weight, boolean isSaltwater, int diameter) {
        super(name, age, weight, isSaltwater);
        this.diameter = diameter;
    }

    public Blowfish(String name, int diameter) {
        super(name, true);
        this.diameter = diameter;
    }

    public void inflate() {
        System.out.println(getName() + " puffs up! Diameter increased to " + (diameter * 2) + "cm!");
    }

    @Override
    public void eat() {
        System.out.println("Blowfish cracks open  shell.");
    }

    @Override
    public void getVoice() {
        System.out.println("Blowfish stays  silent.");
    }

    @Override
    public void sleep() {
        System.out.println("Blowfish sleeps in the water.");
    }

    @Override
    public void move() {
        System.out.println("Blowfish swims.");
    }

    public int getDiameter() {
        return diameter;
    }

    public void setDiameter(int diameter) {
        this.diameter = diameter;
    }

    @Override
    public String toString() {
        return super.toString() + ", Diameter: " + diameter + "cm";
    }
}
