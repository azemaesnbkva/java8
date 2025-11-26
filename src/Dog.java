class Dog extends Animal implements AnimalBehavior, AnimalMove {
    public Dog(String name) {
        super(name);
    }

    public void sleep() {
        System.out.println("Dog sleeps in its kennel");
    }

    public void move() {
        System.out.println("Dog runs");
    }
}
