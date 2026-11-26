package com.ing.zoo.animals;

import com.ing.zoo.behaviour.Herbivore;

public class Sheep extends Animal implements Herbivore {

    public Sheep(String name) {
        super(name);
    }

    @Override 
    public void sayHello() {
        System.out.println("meeeeeehhhheeeee");
    }

    @Override 
    public void eatLeaves() {
        System.out.println("Meh meh  mmmmmm sheepelicous nice!");
    }

}
