package com.ing.zoo.animals;

import com.ing.zoo.behaviour.Herbivore;

public class Hippo extends Animal implements Herbivore {

    public Hippo(String name) {
        super(name);
    }

    @Override 
    public void sayHello() {
        System.out.println("Splash");
    }

    @Override 
    public void eatLeaves() {
        System.out.println("munch munch lovely");
    }
}
