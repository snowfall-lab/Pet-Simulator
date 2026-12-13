public class Fish extends Pet {
    public Fish(String name) {
        super(name);
    }

    @Override
    public String getType() { return "Fish"; }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Blub blub...");
    }

    @Override
    public void doTrick() {
        System.out.println(getName() + " swims in a circle!");
        setMood(getMood() + 5);
    }

    // Fish can be overfed!
    @Override
    public void feed() {
        if (getHunger() == 0) {
            System.out.println(getName() + " is already full. Overfeeding upsets the fish!");
            setMood(getMood() - 15);
        } else {
            super.feed();
        }
    }

    // Fish don't really "play" like dogs - it uses less energy
    @Override
    public void play() {
        System.out.println(getName() + " chases bubbles.");
        setEnergy(getEnergy() - 5);
        setMood(getMood() + 10);
    }
}
