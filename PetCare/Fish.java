public class Fish extends Pet {
    public Fish(String name) {
        super(name);
    }


    public String getType() { return "Fish"; }

  
    public void makeSound() {
        System.out.println(getName() + " says: Blub blub...");
    }


    public void doTrick() {
        System.out.println(getName() + " swims in a circle!");
        setMood(getMood() + 5);
    }

   
    public void feed() {
        if (getHunger() == 0) {
            System.out.println(getName() + " is already full. Overfeeding upsets the fish!");
            setMood(getMood() - 15);
        } else {
            super.feed();
        }
    }

   
    public void play() {
        System.out.println(getName() + " chases bubbles.");
        setEnergy(getEnergy() - 5);
        setMood(getMood() + 10);
    }
}
