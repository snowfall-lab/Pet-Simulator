import java.util.ArrayList;
import java.util.Scanner;

public class PetCareApp {

    private static ArrayList<Pet> pets = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Welcome to Pet Care Simulator ===");
        boolean running = true;

        while (running) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Adopt a pet");
            System.out.println("2. View all pets");
            System.out.println("3. Take care of a pet");
            System.out.println("4. Release a pet");
            System.out.println("5. Exit");

            int choice = readInt("Choose: ");

            switch (choice) {
                case 1: adoptPet(); break;
                case 2: showPets(); break;
                case 3: carePet(); break;
                case 4: releasePet(); break;
                case 5:
                    running = false;
                    System.out.println("Goodbye! Your pets will miss you.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void adoptPet() {
        System.out.println("1. Dog  2. Cat  3. Fish");
        int type = readInt("Pick a type: ");
        System.out.print("Name your pet: ");
        String name = scanner.nextLine();

        Pet pet = null;
        if (type == 1) pet = new Dog(name);
        else if (type == 2) pet = new Cat(name);
        else if (type == 3) pet = new Fish(name);

        if (pet == null) {
            System.out.println("Invalid type.");
        } else {
            pets.add(pet);   // polymorphism: one list holds all pet types
            System.out.println("You adopted " + pet.getType() + " " + pet.getName() + "!");
        }
    }

    private static void showPets() {
        if (pets.isEmpty()) {
            System.out.println("You have no pets yet.");
            return;
        }
        for (int i = 0; i < pets.size(); i++) {
            System.out.println((i + 1) + ". " + pets.get(i));
        }
    }

    private static void carePet() {
        if (pets.isEmpty()) {
            System.out.println("You have no pets yet.");
            return;
        }
        showPets();
        int index = readInt("Select pet number: ") - 1;
        if (index < 0 || index >= pets.size()) {
            System.out.println("Invalid pet number.");
            return;
        }
        Pet pet = pets.get(index);

        System.out.println("1. Feed  2. Play  3. Sleep  4. Trick  5. Listen");
        int action = readInt("What to do? ");

        switch (action) {
            case 1: pet.feed(); break;
            case 2: pet.play(); break;
            case 3: pet.sleep(); break;
            case 4: pet.doTrick(); break;
            case 5: pet.makeSound(); break;
            default: System.out.println("Invalid action."); return;
        }

        // Time passes for ALL pets after each action
        for (Pet p : pets) {
            p.passTime();
        }
        System.out.println("Status: " + pet);
    }

    private static void releasePet() {
        showPets();
        if (pets.isEmpty()) return;
        int index = readInt("Pet number to release: ") - 1;
        if (index >= 0 && index < pets.size()) {
            Pet removed = pets.remove(index);
            System.out.println(removed.getName() + " went to a new home.");
        } else {
            System.out.println("Invalid pet number.");
        }
    }

    // Reads a number safely (no crash if the user types letters)
    private static int readInt(String message) {
        System.out.print(message);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
