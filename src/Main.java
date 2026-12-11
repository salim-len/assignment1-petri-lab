public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Lab Dish 1", 6);

        dish.addMicrobe(new Microbe("Alpha", "E.coli", 85, 1.0));
        dish.addMicrobe(new Microbe("Beta", "Coccus", 45, 1.5));
        dish.addMicrobe(new Microbe("Gamma", "Bacillus", 10, 2.0));

        System.out.println("Start: " + dish);

        for (int cycle = 1; cycle <= 3; cycle = cycle + 1) {
            dish.runCycle(15);
            System.out.println("Cycle " + cycle + ": " + dish);
        }
    }
}