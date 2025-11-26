public class Main {
    public static void main(String[] args) {
        AnimalBehavior[] behaviors = {
                new Dog("Lucky"),
                new Pigeon("Rocky"),
                new Blowfish("Kirby")
        };

        for (int i = 0; i < behaviors.length; i++) {
            behaviors[i].sleep();
        }

        System.out.println();

        Animal[] animals = {
                new Dog("Lucky"),
                new Pigeon("Rocky"),
                new Blowfish("Kirby")
        };

        for (Animal animal : animals) {
            if (animal instanceof AnimalMove) {
                ((AnimalMove) animal).move();
            }
        }

        System.out.println();

        for (Animal animal : animals) {
            AnimalName.name(animal.getName());
        }
    }
}
