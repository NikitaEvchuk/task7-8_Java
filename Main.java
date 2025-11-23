package Animals;

public class Main {
    public static void main(String[] args) {
        Animal[] zoo = new Animal[6];
        zoo[0] = new Mammal("Generic Mammal", 5, 20.5, "Golden");
        zoo[1] = new Dog("Buddy", 3, 12.0, "Black", "Labrador");
        zoo[2] = new Bird("Tweety", "Yellow");
        zoo[3] = new Pigeon("Percy", 2, 0.5, "Grey", "Homing Pigeon");
        zoo[4] = new Fish();
        zoo[4].setName("Goldie");
        zoo[5] = new Blowfish("Puffy", 1, 0.2, true, 15);

        System.out.println("--- ZOO ANIMALS REPORT ---");
        for (Animal animal : zoo) {
            System.out.println(animal);
            animal.eat();
            animal.getVoice();
            System.out.println("--------------------");
        }


        System.out.println("AnimalBehavior Interface (sleep)");
        AnimalBehavior[] behaviorAnimals = new AnimalBehavior[3];
        behaviorAnimals[0] = new Dog("BehaviorDog", "Pug");
        behaviorAnimals[1] = new Pigeon("BehaviorPigeon", "City Dove");
        behaviorAnimals[2] = new Blowfish("BehaviorBlowfish", 12);


        for (AnimalBehavior ab : behaviorAnimals) {
            ab.sleep();
        }

        System.out.println("\n AnimalMove Interface (move) ");

        for (Animal a : zoo) {
            System.out.print(a.getName() + ": ");
            a.move();
        }



        System.out.println("\nAnimalName Interface (name)");
        for (Animal a : zoo) {
            AnimalName.name(a.getName());
        }
    }
}

