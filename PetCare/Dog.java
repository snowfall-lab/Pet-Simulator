public class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    @Override
    public String getType() { return "Dog"; }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Woof! Woof!");
    }

    @Override
    public void doTrick() {
        System.out.println(getName() + " rolls over and gives you a paw!");
        setMood(getMood() + 10);
    }

    // Dogs love playing, so they get extra mood
    @Override
    public void play() {
        super.play();
        setMood(getMood() + 5);
    }
}
