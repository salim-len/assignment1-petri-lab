Salim Lenbay Petri lab (Assignment 1)

 1. What the Program Does (and the main idea)
This program simulates microbes living in a petri dish.
- Microbe: Represents one microbe with a name, species, energy, size, generation, and alive status. It can eat to gain energy, burn energy each step, grow bigger, and divide into a new microbe when its energy is high enough (or dies if energy drops to zero).
- PetriDish: Holds a group of microbes in slots, steps the simulation forward (`tick`), feeds them, removes dead ones, prints reports, and finds stats like the strongest microbe and average energy.
- Main: Runs a sample simulation over multiple ticks so you can see microbes grow, split, and die off.
- PetriTests: Runs automated tests to make sure all the methods work properly.

2.How to Compile and Run
Open a terminal in the project folder and run these commands: (open the folder and press alt+d then type cmd and click enter)

javac -d out src/*.java  // Compiles all Java files inside the src folder and saves the compiled .class files in the out folder.

java -cp out Main       // Runs the Main class using the compiled files.

java -cp out PetriTests // Runs the PetriTests class, which executes tests to check if the program works correctly.


## 3. Screenshots (i cant place ss's here so i will send their location.)
![Main simulation output](docs/screenshots/java%20-cp%20out%20Main.png)

![Main simulation output (second part)](docs/screenshots/java%20-cp%20out%202nd%20part.png)

![PetriTests output](docs/screenshots/java%20-cp%20out%20PetriTests.png)

# 4. QUESTIONS


(a) Why no setters for `species`, `energy`, and `generation`?
`species` and `generation` are fixed once a microbe is created, and `energy` should only change through actions like eating, metabolism.

(b) Why store `int before = count` in `tick()` even though a daughter with `energy <= 50` will not divide at the first tick?
Storing `before` prevents the for loop from considering any microbe born in the current tick, because they should not be considered in the same tick.

(c) One bug I encountered and how I fixed it
When removing dead microbes in `PetriDish`, the array was leaving gaps or shifting slots incorrectly, so I fixed `removeDead()` to compact the array properly and checked it with `PetriTests`.

# 5. THE AI USE.

I used Gemini/Claude/GPT to help me understand this difficult assignment and its requirements, build and debug the code across "Microbe", "PetriDish", and "PetriTests" and "Main.java". Because without AI i would have never written this code.