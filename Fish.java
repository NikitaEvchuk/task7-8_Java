package Animals;

public class Fish extends Animal {
    private boolean isSaltwater;

    public Fish() {
        super();
        this.isSaltwater = false;
    }

    public Fish(String name, int age, double weight, boolean isSaltwater) {
        super(name, age, weight);
        this.isSaltwater = isSaltwater;
    }

    public Fish(String name, boolean isSaltwater) {
        super(name);
        this.isSaltwater = isSaltwater;
    }

    public void swimDeep() {
        System.out.println(getName() + " is diving deeper into the water.");
    }

    @Override
    public void eat() {
        System.out.println("Fish eats plankton");
    }

    @Override
    public void getVoice() {
        System.out.println("Fish makes a bubbling sound");
    }

    public boolean isSaltwater() {
        return isSaltwater;
    }

    public void setSaltwater(boolean saltwater) {
        isSaltwater = saltwater;
    }

    @Override
    public String toString() {
        return super.toString() + ", Saltwater: " + isSaltwater;
    }
}
