class Blowfish extends Animal implements AnimalBehavior, AnimalMove {
    public Blowfish(String name) {
        super(name);
    }

    public void sleep() {
        System.out.println("Blowfish sleeps underwater");
    }

    public void move() {
        System.out.println("Blowfish swims");
    }
}

