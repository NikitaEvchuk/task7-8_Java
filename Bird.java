package Animals;

public class Bird extends Animal {
    private String featherColor;

    public Bird() {
        super();
        this.featherColor = "White";
    }

    public Bird(String name, int age, double weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }

    public Bird(String name, String featherColor) {
        super(name);
        this.featherColor = featherColor;
    }

    public void layEgg() {
        System.out.println(getName() + " laid an egg in the nest.");
    }

    @Override
    public void eat() {
        System.out.println("Bird eats seeds at seeds.");
    }

    @Override
    public void getVoice() {
        System.out.println("Bird chirps.");
    }

    public String getFeatherColor() {
        return featherColor;
    }

    public void setFeatherColor(String featherColor) {
        this.featherColor = featherColor;
    }

    @Override
    public String toString() {
        return super.toString() + ", Feather Color: " + featherColor;
    }
}
