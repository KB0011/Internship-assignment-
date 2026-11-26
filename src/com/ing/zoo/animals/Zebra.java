package com.ing.zoo.animals;

import java.util.Random;

import com.ing.zoo.behaviour.Herbivore;
import com.ing.zoo.behaviour.TrickPerformer;

public class Zebra extends Animal implements Herbivore, TrickPerformer {
    private final Random random = new Random();

    public Zebra(String name) {
        super(name);
    }

    @Override
    public void sayHello() {
        System.out.println("a-ha a-ha");
    }

    @Override
    public void eatLeaves() {
        System.out.println("munch munch zank yee bra");
    }

    @Override 
    public void performTrick() {
        System.out.println(random.nextInt(2) == 0 ? "rolls around" : "standing on one paw");
    }

}
