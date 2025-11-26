class Pigeon extends Animal implements AnimalBehavior, AnimalMove {
    public Pigeon(String name) {
        super(name);
    }

    public void sleep() {
        System.out.println("Pigeon sleeps on the tree");
    }

    public void move() {
        System.out.println("Pigeon flies");
    }
}
