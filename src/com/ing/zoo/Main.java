//@Author Kaouthar Benyounes
// I added a main class, it is more structured now. 

package com.ing.zoo;

import java.util.ArrayList;
import java.util.List;

import com.ing.zoo.animals.Animal;
import com.ing.zoo.animals.Fish;
import com.ing.zoo.animals.Hippo;
import com.ing.zoo.animals.Lion;
import com.ing.zoo.animals.Pig;
import com.ing.zoo.animals.Sheep;
import com.ing.zoo.animals.Tiger;
import com.ing.zoo.animals.Zebra;

public class Main {

    public static void main(String[] args) {
        List<Animal> animals = new ArrayList<Animal>();

        animals.add(new Lion("Henk"));
        animals.add(new Hippo("Elsa"));
        animals.add(new Pig("Dora"));
        animals.add(new Tiger("Wally"));
        animals.add(new Zebra("Marty"));
        animals.add(new Sheep("Shaun"));
        animals.add(new Fish("Guppy"));

        new Zoo(animals).run();
    }

}
