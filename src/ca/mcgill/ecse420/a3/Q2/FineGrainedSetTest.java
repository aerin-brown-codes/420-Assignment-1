package ca.mcgill.ecse420.a3.Q2;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FineGrainedSetTest {
    static FineGrainedSet<Integer> set;

    public static void main(String[] args) {
        // Set up
        set = new FineGrainedSet<Integer>();
        for (int i = 0; i < 11; i++) { // add all numbers 0-10 except 5
            if (i != 5) {
                set.add(i);
            }
        }
        Random randomizer = new Random();
        ExecutorService executor = Executors.newFixedThreadPool(2);
        SetAdd adder = new SetAdd();
        SetContains container = new SetContains();
        SetRemove remover = new SetRemove();

        // Basic tests
        if (!set.contains(1)) {
            System.out.println("Failed basic 'is present' test");
        } else {
            System.out.println("Passed basic 'is present' test");
        }
        if (set.contains(5)) {
            System.out.println("Failed basic 'is not present' test");
        } else {
            System.out.println("Passed basic 'is not present' test");
        }

        System.out.println();

        // Check order manually to see if done properly
        for (int i = 0; i < 20; i++) { // Repeat for various interleavings
            // Add 5 & check contains
            // Randomize order in executor (for a little extra scheduler noise) & run both
            if (randomizer.nextBoolean()) {
                executor.execute(adder);
                executor.execute(container);
            } else {
                executor.execute(container);
                executor.execute(adder);
            }
            try { // to space out results properly
                Thread.sleep(100);
            } catch (Exception e) {
            }
            System.out.println();
            
            // Remove 5 & check contains
            // Randomize order in executor (for a little extra scheduler noise) & run both
            if (randomizer.nextBoolean()) {
                executor.execute(remover);
                executor.execute(container);
            } else {
                executor.execute(container);
                executor.execute(remover);
            }
            try { // to space out results properly
                Thread.sleep(100);
            } catch (Exception e) {
            }
            System.out.println();
        }
    }

    public static class SetAdd implements Runnable {
        public void run() {
            set.add(5);
            System.out.println("Added 5");
        }
    }

    public static class SetRemove implements Runnable {
        public void run() {
            set.remove(5);
            System.out.println("Removed 5");
        }
    }

    public static class SetContains implements Runnable {
        public void run() {
            if (set.contains(5)) {
                System.out.println("Contains 5");
            }
            else {
                System.out.println("Does not contain 5");
            }
        }
    }
    
}
