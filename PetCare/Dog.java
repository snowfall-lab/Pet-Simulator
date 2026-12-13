public class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    public String getType() { return "Dog"; }


    public void makeSound() {
        System.out.println(getName() + " says: Woof! Woof!");
    }


    public void doTrick() {
        System.out.println(getName() + " rolls over and gives you a paw!");
        setMood(getMood() + 10);
    }

  
    public void play() {
        super.play();
        setMood(getMood() + 5);
    }
}
