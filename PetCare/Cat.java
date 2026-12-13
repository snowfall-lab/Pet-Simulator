public class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }


    public String getType() { return "Cat"; }

   
    public void makeSound() {
        System.out.println(getName() + " says: Meow~");
    }

    public void doTrick() {
        System.out.println(getName() + " jumps onto the shelf gracefully!");
        setMood(getMood() + 8);
    }

    public void sleep() {
        super.sleep();
        setEnergy(getEnergy() + 10);
    }
}
