// Abstract parent class for all pets.
// Encapsulation: fields are private, accessed through getters/setters.
public abstract class Pet {
    private String name;
    private int hunger;  // 0 = full, 100 = starving
    private int energy;  // 0 = exhausted, 100 = full of energy
    private int mood;    // 0 = sad, 100 = very happy

    public Pet(String name) {
        this.name = name;
        this.hunger = 30;
        this.energy = 70;
        this.mood = 70;
    }

    // ---------- Getters ----------
    public String getName() { return name; }
    public int getHunger() { return hunger; }
    public int getEnergy() { return energy; }
    public int getMood() { return mood; }

    // ---------- Setters (keep values between 0 and 100) ----------
    protected void setHunger(int value) { hunger = clamp(value); }
    protected void setEnergy(int value) { energy = clamp(value); }
    protected void setMood(int value) { mood = clamp(value); }

    private int clamp(int value) {
        if (value < 0) return 0;
        if (value > 100) return 100;
        return value;
    }

    // ---------- Common actions (subclasses may override) ----------
    public void feed() {
        setHunger(hunger - 30);
        setMood(mood + 5);
        System.out.println(name + " enjoyed the meal!");
    }

    public void play() {
        if (energy < 20) {
            System.out.println(name + " is too tired to play. Let it sleep!");
            return;
        }
        setEnergy(energy - 20);
        setHunger(hunger + 15);
        setMood(mood + 20);
        System.out.println(name + " had fun playing!");
    }

    public void sleep() {
        setEnergy(energy + 40);
        setHunger(hunger + 10);
        System.out.println(name + " took a nice nap.");
    }

    // Time passes after every action
    public void passTime() {
        setHunger(hunger + 5);
        setEnergy(energy - 5);
        if (hunger > 70) {
            setMood(mood - 10);
        }
    }

    // ---------- Abstract methods: every pet MUST implement these ----------
    public abstract String getType();
    public abstract void makeSound();
    public abstract void doTrick();

    @Override
    public String toString() {
        return getType() + " " + name
                + " | Hunger: " + hunger
                + " | Energy: " + energy
                + " | Mood: " + mood;
    }
}
