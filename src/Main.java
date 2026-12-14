public class Main {
    public static void main(String[] args) {
        Microbe invalidSample = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid microbe sample: " + invalidSample);

        PetriDish dish = new PetriDish("Colony Dish", 10);

        Microbe m1 = new Microbe("Salim", "E.coli", 85, 1.5);
        Microbe m2 = new Microbe("Viper", "E.coli", 65, 3.5);
        Microbe m3 = new Microbe("Atlas", "Bacillus", 70, 3.0);
        Microbe m4 = new Microbe("Nyx", "Bacillus", 55, 2.5);
        Microbe m5 = new Microbe("Koda", "E.coli", 40, 2.0);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        System.out.println("Initial state:");
        dish.printReport();

        for (int step = 1; step <= 8; step++) {
            if (step <= 2) {
                dish.feedAll(15);
            }
            int daughtersAdded = dish.tick();
            int deadRemoved = dish.removeDead();
            System.out.println("--- Tick " + step + " (daughters added: "
                    + daughtersAdded + ", dead removed: " + deadRemoved + ") ---");
            dish.printReport();
        }

        System.out.println("=== Final Summary ===");
        System.out.println(dish.toString());
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}