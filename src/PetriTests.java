public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String testName, boolean condition) {
        if (condition) {
            passed = passed + 1;
        } else {
            failed = failed + 1;
            System.out.println("FAIL: " + testName);
        }
    }

    public static void main(String[] args) {
        Microbe m1 = new Microbe("  ", "", -5, 20.0);
        check("default name when blank", "microbe".equals(m1.getName()));
        check("default species when blank", "unknown".equals(m1.getSpecies()));
        check("default energy when out of range", m1.getEnergy() == 50);
        check("default size when out of range", m1.getSize() == 1.0);
        check("starts at gen 1 and alive", m1.getGeneration() == 1 && m1.isAlive());

        Microbe m2 = new Microbe("B1", "E.coli");
        check("2-arg constructor energy 50", m2.getEnergy() == 50);
        check("2-arg constructor size 1.0", m2.getSize() == 1.0);
        check("invalid name rejected", !m2.setName(""));
        check("invalid size rejected", !m2.setSize(0.1));
        check("valid size accepted", m2.setSize(2.0));

        check("eat caps at 100 without overflow", m2.eat(Integer.MAX_VALUE) && m2.getEnergy() == 100);
        check("can divide at energy >= 80", m2.canDivide());

        Microbe child = m2.divide();
        check("divide creates daughter", child != null);
        if (child != null) {
            check("daughter generation is 2", child.getGeneration() == 2);
            check("daughter name has -g2", child.getName().equals("B1-g2"));
        }

        Microbe weak = new Microbe("Tiny", "Coccus", 2, 1.0);
        weak.live();
        check("weak microbe dies when energy reaches 0", !weak.isAlive() && weak.getEnergy() == 0);
        check("dead microbe cannot eat", !weak.eat(10));

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}