public class PetriDish {
    private String name;
    private Microbe[] microbes;
    private int count;

    public PetriDish(String name, int capacity) {
        if (name == null || name.isBlank()) {
            this.name = "dish";
        } else {
            this.name = name;
        }

        int safeCapacity;
        if (capacity <= 0) {
            safeCapacity = 10;
        } else {
            safeCapacity = capacity;
        }

        this.microbes = new Microbe[safeCapacity];
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return microbes.length;
    }

    public int getCount() {
        return count;
    }

    public boolean addMicrobe(Microbe microbe) {
        if (microbe == null) {
            return false;
        }
        if (count >= microbes.length) {
            return false;
        }
        microbes[count] = microbe;
        count = count + 1;
        return true;
    }

    public int countAlive() {
        int aliveCount = 0;
        for (int i = 0; i < count; i = i + 1) {
            if (microbes[i] != null && microbes[i].isAlive()) {
                aliveCount = aliveCount + 1;
            }
        }
        return aliveCount;
    }

    public int totalEnergy() {
        int sum = 0;
        for (int i = 0; i < count; i = i + 1) {
            if (microbes[i] != null && microbes[i].isAlive()) {
                sum = sum + microbes[i].getEnergy();
            }
        }
        return sum;
    }

    public void runCycle(int foodPerMicrobe) {
        int currentTotal = count;
        for (int i = 0; i < currentTotal; i = i + 1) {
            Microbe current = microbes[i];
            if (current != null && current.isAlive()) {
                if (foodPerMicrobe > 0) {
                    current.eat(foodPerMicrobe);
                }
                current.live();
                if (current.isAlive() && current.canDivide()) {
                    Microbe daughter = current.divide();
                    if (daughter != null) {
                        addMicrobe(daughter);
                    }
                }
            }
        }
    }

    @Override
    public String toString() {
        return name + " | microbes: " + count + "/" + microbes.length + " | alive: " + countAlive() + " | total energy: " + totalEnergy();
    }
}