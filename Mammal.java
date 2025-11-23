package Animals;

public class Mammal extends Animal {
    private String furColor;

    public Mammal() {
        this.furColor = "Brown";
    }


    public Mammal(String name, int age, double weight, String furColor) {
        super(name, age, weight);
        this.furColor = furColor;
    }


    public Mammal(String name, String furColor) {
        super(name);
        this.furColor = furColor;
    }

    public void run() {
        System.out.println(getName() + " is running on four legs.");
    }

    @Override
    public void eat() {
        System.out.println("Mammal eats food.");
    }

    @Override
    public void getVoice() {
        System.out.println("Mammal makes a sound like a grunt.");
    }

    public String getFurColor() {
        return furColor;
    }

    public void setFurColor(String furColor) {
        this.furColor = furColor;
    }

    @Override
    public String toString() {
        return super.toString() + ", Fur Color: " + furColor;
    }
}