public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases
        Microbe m1 = new Microbe("Alpha", "E.coli", 60, 2.0);
        check("Normal microbe initializes fields properly",
                m1.getName().equals("Alpha")
                        && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 60
                        && m1.getSize() == 2.0
                        && m1.getGeneration() == 1
                        && m1.isAlive());

        check("Normal eat increases energy and metabolism is ceil(size*3)",
                m1.eat(20) && m1.getEnergy() == 80 && m1.metabolism() == 6);

        Microbe parent = new Microbe("Beta", "Bacillus", 90, 1.5);
        Microbe child = parent.divide();
        check("Normal division splits energy and creates gen 2 daughter",
                child != null
                        && parent.getEnergy() == 45
                        && child.getEnergy() == 45
                        && child.getName().equals("Beta-g2")
                        && child.getGeneration() == 2
                        && child.isAlive());

        // Boundary cases
        Microbe boundary = new Microbe("Edge", "E.coli", 0, 0.5);
        check("Boundary energy 0 stays alive until first live()",
                boundary.getEnergy() == 0 && boundary.isAlive());

        boundary.live();
        check("Boundary live() at 0 energy marks microbe dead with 0 energy",
                !boundary.isAlive() && boundary.getEnergy() == 0);

        Microbe capTest = new Microbe("Cap", "E.coli", 90, 10.0);
        check("Boundary eat avoids integer overflow and caps at 100",
                capTest.eat(Integer.MAX_VALUE) && capTest.getEnergy() == 100);

        PetriDish smallDish = new PetriDish("Small", 1);
        Microbe extra = new Microbe("Extra", "E.coli");
        check("Boundary dish capacity 1 accepts first and rejects second",
                smallDish.add(capTest) && !smallDish.add(extra));

        // Invalid cases
        Microbe invalid = new Microbe("   ", "", 500, Double.NaN);
        check("Invalid constructor values fall back to defaults without NaN",
                invalid.getName().equals("microbe")
                        && invalid.getSpecies().equals("unknown")
                        && invalid.getEnergy() == 50
                        && invalid.getSize() == 1.0);

        check("Invalid setters and negative/zero food are rejected",
                !invalid.setName("")
                        && !invalid.setSize(Double.NaN)
                        && !invalid.setSize(10.1)
                        && !invalid.eat(0)
                        && !invalid.eat(-15)
                        && invalid.divide() == null);

        PetriDish deadCleanupDish = new PetriDish("Cleanup", 3);
        Microbe dieSoon = new Microbe("Doomed", "E.coli", 3, 2.0);
        Microbe survivor = new Microbe("Survivor", "E.coli", 60, 1.0);
        deadCleanupDish.add(dieSoon);
        deadCleanupDish.add(survivor);
        deadCleanupDish.tick();
        int removed = deadCleanupDish.removeDead();
        check("removeDead removes dead microbes and compacts array with no gaps",
                removed == 1
                        && deadCleanupDish.getCount() == 1
                        && deadCleanupDish.get(0) == survivor
                        && deadCleanupDish.get(1) == null);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}