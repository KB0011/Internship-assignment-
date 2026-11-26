package com.ing.zoo.animals;

import java.util.Random;

import com.ing.zoo.behaviour.Carnivore;
import com.ing.zoo.behaviour.TrickPerformer;

public class Tiger extends Animal implements Carnivore, TrickPerformer {
    private final Random random = new Random();

    public Tiger(String name) {
        super(name);
    }

    @Override
    public void sayHello() {
        System.out.println("rraaarww");
    }

    @Override
    public void eatMeat() {
        System.out.println("nomnomnom oink wubalubadubdub");
    }

    @Override
    public void performTrick() {
        System.out.println(random.nextInt(2) == 0 ? "jumps in tree" : "scratches ears");
    }
}
