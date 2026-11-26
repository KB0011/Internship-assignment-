package com.ing.zoo.animals;

import java.util.Random;

import com.ing.zoo.behaviour.Carnivore;
import com.ing.zoo.behaviour.Herbivore;
import com.ing.zoo.behaviour.TrickPerformer;

public class Pig extends Animal implements Herbivore, Carnivore, TrickPerformer {
    private final Random random = new Random();

    public Pig(String name) {
        super(name);
    }

    @Override
    public void sayHello() {
        System.out.println("oink oink");
    }

    @Override
    public void eatLeaves() {
        System.out.println("munch munch oink");
    }

    @Override
    public void eatMeat() {
        System.out.println("nomnomnom oink thx");
    }

    @Override
    public void performTrick() {
        System.out.println(random.nextInt(2) == 0 ? "rolls in the mud" : "runs in circles");
    }
}
