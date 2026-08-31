package oop.lsp;

import java.util.ArrayList;
import java.util.List;
public class Main {

    public static void moveBird(Moveable bird) {
        bird.move();
    }
    public static void makeBirdFly(Flyable bird) {
        bird.fly();
    }
    public static void main(String[] args) {
        // Create different bird objects
        Penguin penguin = new Penguin();
        Sparrow sparrow = new Sparrow();
        Ostrich ostrich = new Ostrich();
        Eagle eagle = new Eagle();

        // All bird objects implement Moveable,
        List<Moveable> birds = new ArrayList<>();

        birds.add(penguin);
        birds.add(sparrow);
        birds.add(ostrich);
        birds.add(eagle);

        System.out.println("=== All Birds Move ===");

        for (Moveable bird : birds) {
            bird.move();
        }

        System.out.println();

        System.out.println("=== Flying Birds ===");

        // Only Flyable birds are passed to this method.
        makeBirdFly(sparrow);
        makeBirdFly(eagle);

        System.out.println();

        System.out.println("=== LSP Demonstration ===");

        // A Flyable can be used wherever a Moveable is expected.
        Moveable flyingBird1 = sparrow;
        Moveable flyingBird2 = eagle;

        moveBird(flyingBird1);
        moveBird(flyingBird2);

        // Penguin and Ostrich are also valid Moveable objects.
        moveBird(penguin);
        moveBird(ostrich);
    }
}