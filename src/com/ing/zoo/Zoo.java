// @Author Kaouthar Benyounes 

package com.ing.zoo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.ing.zoo.animals.Animal;
import com.ing.zoo.animals.Fish;
import com.ing.zoo.animals.Hippo;
import com.ing.zoo.animals.Lion;
import com.ing.zoo.animals.Pig;
import com.ing.zoo.animals.Sheep;
import com.ing.zoo.animals.Tiger;
import com.ing.zoo.animals.Zebra;
import com.ing.zoo.behaviour.Carnivore;
import com.ing.zoo.behaviour.Herbivore;
import com.ing.zoo.behaviour.TrickPerformer;

public class Zoo {

    private static final String HELLO = "hello";
    private static final String GIVE_NAMES = "give names";
    private static final String GIVE_LEAVES = "give leaves";
    private static final String GIVE_MEAT = "give meat";
    private static final String PERFORM_TRICK = "perform trick";

    private final List<Animal> animals = new ArrayList<Animal>();

    public Zoo() {

        animals.add(new Lion("Henk"));
        animals.add(new Hippo("Elsa"));
        animals.add(new Pig("Dora"));
        animals.add(new Tiger("Wally"));
        animals.add(new Zebra("Marty"));
        animals.add(new Sheep("Shaun"));
        animals.add(new Fish("Guppy"));
    }

    public static void main(String[] args) {
        new Zoo().run();
    }

    private void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("command: ");
        while (scanner.hasNextLine()) {
            handle(scanner.nextLine().trim());
            System.out.print("command: ");
        }
        scanner.close();
    }

    private void handle(String input) {
        if (input.isEmpty())
            return;

        String command = input.toLowerCase();

        if (command.equals(HELLO)) {
            animals.forEach(Animal::sayHello);
        } else if (command.startsWith(HELLO + " ")) {
            sayHelloTo(input.substring(HELLO.length()).trim());
        } else if (command.equals(GIVE_LEAVES)) {
            for (Animal animal : animals) {
                if (animal instanceof Herbivore) {
                    ((Herbivore) animal).eatLeaves();
                }
            }
        } else if (command.equals(GIVE_MEAT)) {
            for (Animal animal : animals) {
                if (animal instanceof Carnivore) {
                    ((Carnivore) animal).eatMeat();
                }
            }
        } else if (command.equals(PERFORM_TRICK)) {
            for (Animal animal : animals) {
                if (animal instanceof TrickPerformer) {
                    ((TrickPerformer) animal).performTrick();
                }
            }
        } else if (command.equals(GIVE_NAMES)) {
            animals.forEach(animal -> System.out.println(animal.getName()));
        } else {
            System.out.println("Unknown command: " + input);
        }
    }

    private void sayHelloTo(String name) {
        for (Animal animal : animals) {
            if (animal.getName().equalsIgnoreCase(name)) {
                animal.sayHello();
                return;
            }
        }
        System.out.println("Unknown animal: " + name);
    }
}