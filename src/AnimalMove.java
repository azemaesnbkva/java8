interface AnimalMove {
    default void move() {
        System.out.println("Animal " + this.getClass().getSimpleName() + " moves in general way");
    }
}

