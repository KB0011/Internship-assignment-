package com.ing.zoo.animals;

import java.util.Random;

import com.ing.zoo.behaviour.Carnivore;
import com.ing.zoo.behaviour.Herbivore;
import com.ing.zoo.behaviour.TrickPerformer;

public class Fish extends Animal implements Carnivore, Herbivore, TrickPerformer {
    private final Random random = new Random();

    public Fish(String name) {
        super(name);
    }

    @Override
    public void sayHello() {
        System.out.println("blub blub");
    }

    @Override
    public void eatMeat() {
        System.out.println("mmmm fishyyyy");
    }

    @Override
    public void eatLeaves() {
        System.out.println("crunchy yum!");
    }

    @Override
    public void performTrick() {
        String[] tricks = {
                "swims in circles",
                "moonwalking like Michael Fishson",
                "dancing like a disco fish"
        };
        System.out.println(tricks[random.nextInt(tricks.length)]);
    }
}
