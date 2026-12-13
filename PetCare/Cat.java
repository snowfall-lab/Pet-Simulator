public class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }

    @Override
    public String getType() { return "Cat"; }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Meow~");
    }

    @Override
    public void doTrick() {
        System.out.println(getName() + " jumps onto the shelf gracefully!");
        setMood(getMood() + 8);
    }

    // Cats gain more energy from sleeping
    @Override
    public void sleep() {
        super.sleep();
        setEnergy(getEnergy() + 10);
    }
}
